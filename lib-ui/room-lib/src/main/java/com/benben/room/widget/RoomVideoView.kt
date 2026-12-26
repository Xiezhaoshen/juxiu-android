package com.benben.room.widget

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.recyclerview.widget.LinearLayoutManager
import com.benben.bean.RoomSeatBean
import com.benben.frame.base.manager.AccountManger
import com.benben.frame.base.utils.permission.PermissionInterceptor
import com.benben.room.R
import com.benben.room.bean.UpWheatBean
import com.benben.room.databinding.LayoutVideoRoomBinding
import com.benben.room.widget.room.RoomDataManager
import com.benben.room.widget.room.adapter.VideoWheatAdapter
import com.benben.room.widget.room.interfaces.RoomWheatListener
import com.blankj.utilcode.util.ObjectUtils
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.hjq.permissions.OnPermissionCallback
import com.hjq.permissions.XXPermissions
import com.tencent.trtc.TRTCCloud
import com.tencent.trtc.TRTCCloudDef
import com.tencent.trtc.TRTCCloudDef.TRTCRenderParams
import com.yanzhenjie.permission.runtime.Permission

/**
 * 单人直播
 */
class RoomVideoView(context: Context) : FrameLayout(context) {
    private var listener: RoomWheatListener? = null
    private var videoWheatAdapter: VideoWheatAdapter? = null
    private var liveRoomListener: RoomDataManager.LiveRoomListener? = null
    private val mPermissionList: Array<String> =
        arrayOf(Permission.RECORD_AUDIO, Permission.CAMERA)
    private val mBinding: LayoutVideoRoomBinding by lazy {
        LayoutVideoRoomBinding.inflate(LayoutInflater.from(context), this, true)
    }

    init {
        initView()
    }

    fun initView() {
        initWheatAdapter()
        initListener()
        initData()
    }

    private fun initData() {
        val roomDetails = RoomDataManager.getInstance().roomDetails ?: return
        refreshSeatData(RoomDataManager.getInstance().roomSeatBeans)
        Glide.with(mBinding.root.context)
            .load(roomDetails.userAvatar)
            .placeholder(R.mipmap.ic_default_room_bg)
            .error(R.mipmap.ic_default_room_bg)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .transition(DrawableTransitionOptions.withCrossFade(300))
            .into(mBinding.ivVideoCover)
        startMainVideo()
    }

    /**
     * 连麦条与座位全量对齐（排除房主位）。拉座/退房残留/最小化回房必走。
     */
    fun refreshSeatData(seats: List<RoomSeatBean>?) {
        val roomDetails = RoomDataManager.getInstance().roomDetails ?: return
        val hostId = roomDetails.userId
        val list = (seats ?: emptyList())
            .filter { ObjectUtils.isNotEmpty(it.userId) && it.userId != hostId }
            .toMutableList()
        videoWheatAdapter?.setList(list)
    }

    /** 最小化回房后重新挂到 Manager，避免仍指向已销毁实例 */
    fun rebindLiveRoomListener() {
        initListener()
    }

    /**
     * 根据房主身份加载主画面视频：房主推流，观众拉流。
     * 主播推流认 Manager.isOpenCamera / isOpenMic，麦位缺失或 isCamera 缺省不挡本地预览。
     */
    fun startMainVideo() {
        val dataManager = RoomDataManager.getInstance()
        val cloud = dataManager.cloud ?: return
        val roomDetails = dataManager.roomDetails ?: return
        val currentUserId = AccountManger.getInstance().userId
        val isOwner = dataManager.isSingleLiveRoomHost()
                || (ObjectUtils.isNotEmpty(currentUserId) && currentUserId == roomDetails.userId)

        val trtcRenderParams = TRTCRenderParams().apply {
            rotation = TRTCCloudDef.TRTC_VIDEO_ROTATION_0
            fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL
            mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO
        }

        if (isOwner) {
            if (dataManager.isLocalPreviewInPk) return
            cloud.switchRole(TRTCCloudDef.TRTCRoleAnchor)
            applyHostLocalAv(cloud, dataManager, trtcRenderParams)
        } else {
            // 观众：麦位缺失当开；仅 isCamera!=1 跳过（bean 默认 isCamera=1，避免 Gson 缺省 0 误关）
            val hostSeat = dataManager.roomSeatBeans.firstOrNull {
                ObjectUtils.isNotEmpty(it.userId) && it.userId == roomDetails.userId
            }
            if (hostSeat != null && hostSeat.isCamera != 1) {
                cloud.stopRemoteView(roomDetails.userId, TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG)
                return
            }
            cloud.setRemoteRenderParams(
                roomDetails.userId,
                TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG,
                trtcRenderParams
            )
            cloud.startRemoteView(
                roomDetails.userId,
                TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG,
                mBinding.txCloudVideoView
            )
        }
    }

    private fun applyHostLocalAv(
        cloud: TRTCCloud,
        dataManager: RoomDataManager,
        trtcRenderParams: TRTCRenderParams
    ) {
        val openCamera = dataManager.isOpenCamera
        val openMic = dataManager.isOpenMic
        // PK 宫格已接管本地预览：主画面不得再发起 startLocalPreview，否则关开摄像头后画面回到主画面
        if (dataManager.isLocalPreviewInPk) return
        if (openCamera) {
            val act = context as? Activity ?: return
            if (act.isFinishing || act.isDestroyed) return
            XXPermissions.with(context)
                .interceptor(PermissionInterceptor())
                .permission(mPermissionList)
                .request { _, allGranted ->
                    if (allGranted) {
                        // 权限回调可能晚于 PK 宫格接管，必须二次确认宿主归属
                        if (!dataManager.isLocalPreviewInPk) {
                            cloud.setLocalRenderParams(trtcRenderParams)
                            cloud.startLocalPreview(
                                dataManager.roomDetails.isFrontCamera,
                                mBinding.txCloudVideoView
                            )
                        }
                        if (openMic) {
                            cloud.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC)
                        } else {
                            cloud.stopLocalAudio()
                        }
                    }
                }
        } else {
            cloud.stopLocalPreview()
        }
    }

    /**
     * 停止主画面视频
     */
    fun stopMainVideo() {
        val dataManager = RoomDataManager.getInstance()
        val cloud = dataManager.cloud ?: return
        val roomDetails = dataManager.roomDetails ?: return
        val isOwner = dataManager.isSingleLiveRoomHost()
        if (isOwner) {
            // PK 宫格正在用本地预览时，主画面 detach 不能顺手停掉宫格流
            if (dataManager.isLocalPreviewInPk) return
            cloud.stopLocalPreview()
            cloud.stopLocalAudio()
        } else {
            cloud.stopRemoteView(roomDetails.userId, TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG)
        }
    }

    /**
     * PK 宫格接管本地预览：只卸主画面的本地预览，保留音频上行。
     */
    fun detachMainLocalPreview() {
        val dm = RoomDataManager.getInstance()
        if (dm.isSingleLiveRoomHost) {
            dm.cloud?.stopLocalPreview()
        }
    }

    /**
     * 房间监听
     */
    private fun initListener() {
        val dataManager = RoomDataManager.getInstance()
        val liveListener = object : RoomDataManager.LiveRoomListener {
            override fun switchCamera(isFrontCamera: Boolean) {
                dataManager.cloud?.deviceManager?.switchCamera(isFrontCamera)
            }

            override fun openCamera(wheatId: String) {
                dataManager.cloud?.let { cloud ->
                    val roomDetails = dataManager.roomDetails ?: return
                    val trtcRenderParams = TRTCRenderParams().apply {
                        rotation = TRTCCloudDef.TRTC_VIDEO_ROTATION_0
                        fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL
                        mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO
                    }
                    // wheatId=-1：本人按 Manager 落态（主播主流 / 连麦嘉宾连麦条）
                    if (wheatId == "-1" || ObjectUtils.isEmpty(wheatId)) {
                        if (dataManager.isSingleLiveRoomHost()) {
                            applyHostLocalAv(cloud, dataManager, trtcRenderParams)
                        } else {
                            videoWheatAdapter?.applySelfCameraFromManager(dataManager.isOpenCamera)
                        }
                        return
                    }
                    val roomSeatBeans =
                        RoomDataManager.getInstance().roomSeatBeans as MutableList<RoomSeatBean>
                    val seatBean = roomSeatBeans.find { data ->
                        data.id == wheatId
                    }
                    if (seatBean == null) {
                        if (dataManager.isSingleLiveRoomHost()) {
                            applyHostLocalAv(cloud, dataManager, trtcRenderParams)
                        } else {
                            videoWheatAdapter?.applySelfCameraFromManager(dataManager.isOpenCamera)
                        }
                        return
                    }
                    val isOwnerSeat = seatBean.userId == roomDetails.userId
                            || dataManager.isSingleLiveRoomHost()
                            && seatBean.userId == AccountManger.getInstance().userId
                    if (isOwnerSeat) {
                        if (AccountManger.getInstance().userId == roomDetails.userId
                            || dataManager.isSingleLiveRoomHost()
                        ) {
                            applyHostLocalAv(cloud, dataManager, trtcRenderParams)
                        } else {
                            val isCamera = dataManager.isOpenCamera || seatBean.isCamera == 1
                            if (isCamera) {
                                cloud.setRemoteRenderParams(
                                    roomDetails.userId,
                                    TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG,
                                    trtcRenderParams
                                )
                                cloud.startRemoteView(
                                    roomDetails.userId,
                                    TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG,
                                    mBinding.txCloudVideoView
                                )
                            } else {
                                cloud.stopRemoteView(
                                    roomDetails.userId,
                                    TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG
                                )
                            }
                        }
                    } else {
                        // 连麦嘉宾：座位 isCamera 已由 setCameraStatus 写入，按 userId 刷条
                        videoWheatAdapter?.updateCameraByUserId(seatBean.userId)
                    }
                }
            }

            override fun onDownWheat(upWheatBean: UpWheatBean?) {
                upWheatBean ?: return
                var uid = upWheatBean.user_id
                if (ObjectUtils.isEmpty(uid)) {
                    uid = upWheatBean.userId
                }
                // 座位可能已先被 refreshLiveSeatList 清掉，Adapter 按位停流会 miss；本人先硬停本地 AV
                if (uid == AccountManger.getInstance().userId
                    && !RoomDataManager.getInstance().isSingleLiveRoomHost()
                ) {
                    RoomDataManager.getInstance().cloud?.let { cloud ->
                        cloud.stopLocalPreview()
                        cloud.stopLocalAudio()
                        cloud.switchRole(TRTCCloudDef.TRTCRoleAudience)
                    }
                }
                if (ObjectUtils.isNotEmpty(uid)) {
                    videoWheatAdapter?.onUserDownWheat(uid)
                }
            }

            override fun upWheat(data: UpWheatBean?) {
                data?.let {
                    var wheatList = it.wheatList.toList()
                    wheatList = filerWheatList(wheatList)
                    val filter = wheatList.firstOrNull { it1 ->
                        it1.userId == data.user_id
                    }
                    if (data.user_id == AccountManger.getInstance().userId) {
                        // 用 Manager 已对齐摄像/麦态的座位，勿用 IM 原 bean（常缺 isCamera）
                        val selfSeat = RoomDataManager.getInstance().myRoomSeatBean ?: filter
                        getMyPermissions(selfSeat)
                    } else {
                        videoWheatAdapter?.onUserUpWheat(filter)
                    }
                }
            }

            override fun onMicStatus(userId: String?, isOpenMic: Boolean) {
                videoWheatAdapter?.onUserMicStatus(userId, isOpenMic)
                if (AccountManger.getInstance().userId == userId
                    || (ObjectUtils.isEmpty(userId) && dataManager.isSingleLiveRoomHost())
                ) {
                    RoomDataManager.getInstance().cloud?.let {
                        if (isOpenMic) {
                            it.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC)
                        } else {
                            it.stopLocalAudio()
                        }
                    }
                }
            }

            override fun onShowWheatAperture(userVolumeInfo: ArrayList<TRTCCloudDef.TRTCVolumeInfo>) {
                videoWheatAdapter?.isShowAvatarAperture(userVolumeInfo)
            }

            override fun updateWheatData(data: List<RoomSeatBean>) {
                // 礼物值局部更新保留；全量对齐走 refreshLiveSeatList
                videoWheatAdapter?.setWheatInfo(data)
            }

            override fun refreshLiveSeatList(data: List<RoomSeatBean>) {
                refreshSeatData(data)
            }
        }
        liveRoomListener = liveListener
        dataManager.setLiveRoomListener(liveListener)
    }

    fun setRoomWheatListener(listener: RoomWheatListener) {
        this.listener = listener
    }

    /**
     * 开启本地视频
     */
    fun startLocalVideo() {
        if (RoomDataManager.getInstance().isLocalPreviewInPk) return
        RoomDataManager.getInstance().cloud?.let { cloud ->
            val trtcRenderParams = TRTCRenderParams().apply {
                rotation = TRTCCloudDef.TRTC_VIDEO_ROTATION_0
                fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL
                mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO
            }
            cloud.switchRole(TRTCCloudDef.TRTCRoleAnchor)
            cloud.setLocalRenderParams(trtcRenderParams)
            // 用房间记录的前后摄像头状态，避免用户切过后置后又被强制切回前置
            val frontCamera = RoomDataManager.getInstance().roomDetails?.isFrontCamera ?: true
            cloud.startLocalPreview(frontCamera, mBinding.txCloudVideoView)
        }
    }

    fun stopLocalVideo() {
        stopMainVideo()
    }

    fun initWheatAdapter() {
        mBinding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@RoomVideoView.context)
            videoWheatAdapter =
                VideoWheatAdapter("1" == RoomDataManager.getInstance().roomDetails.showGiftNum).apply {
                    setOnItemClickListener { adapter, view, i ->
                        //打开名片
                        listener?.onUserCard(videoWheatAdapter?.data?.getOrNull(i)?.userId)
                    }
                }
            videoWheatAdapter?.setOnItemChildClickListener { adapter, view, i ->
                val bean = videoWheatAdapter?.data?.getOrNull(i) ?: return@setOnItemChildClickListener
                val isSelf = AccountManger.getInstance().userId == bean.userId
                when (view.id) {
                    R.id.iv_video_status -> {
                        // 摄像仅本人可点（连麦条也只对自己显示该按钮）
                        if (isSelf) {
                            RoomDataManager.getInstance().openCamera(bean.id)
                        }
                    }

                    R.id.iv_video_disconnect -> {
                        // 本人挂断；房主抱下他人另有入口时也可走此回调
                        listener?.onUserDownWheat(bean.userId)
                    }

                    R.id.iv_mic_status -> {
                        if (isSelf) {
                            listener?.onMicClick(bean)
                        }
                    }
                }
            }
            adapter = videoWheatAdapter
        }
    }

    private fun getMyPermissions(filter: RoomSeatBean?) {
        val act = context as? Activity ?: return
        if (act.isFinishing || act.isDestroyed) return
        val xxPermissions = XXPermissions.with(context)
        xxPermissions.interceptor(PermissionInterceptor())
        xxPermissions.permission(mPermissionList)
        xxPermissions.request(object : OnPermissionCallback {
            override fun onGranted(
                p0: List<String?>,
                all: Boolean
            ) {
                initParams()
                videoWheatAdapter?.onUserUpWheat(seatBean = filter)
            }

            override fun onDenied(permissions: List<String?>, doNotAskAgain: Boolean) {
                super.onDenied(permissions, doNotAskAgain)
                initParams()
                videoWheatAdapter?.onUserUpWheat(seatBean = filter)
            }
        })
    }

    private fun initParams() {
        RoomDataManager.getInstance().cloud?.let {
            val params = TRTCCloudDef.TRTCAudioVolumeEvaluateParams()
            params.enableSpectrumCalculation = false
            params.enableVadDetection = true
            params.interval = 600
            it.enableAudioVolumeEvaluation(true, params)
            it.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC)
            it.muteLocalAudio(false)
            val trtcRenderParams = TRTCRenderParams().apply {
                rotation = TRTCCloudDef.TRTC_VIDEO_ROTATION_0
                fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL
                mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO
            }
            it.setLocalRenderParams(trtcRenderParams)
        }
    }

    private fun filerWheatList(wheatData: List<RoomSeatBean>): List<RoomSeatBean> {
        val userId = RoomDataManager.getInstance().roomDetails.userId
        return wheatData.filter { it.userId != null && it.userId.isNotEmpty() && it.userId != userId }
    }

    override fun onDetachedFromWindow() {
        val dm = RoomDataManager.getInstance()
        // 仅卸掉自己挂的 listener，勿误清最小化回房后新实例已重绑的 listener
        if (liveRoomListener != null && dm.liveRoomListener === liveRoomListener) {
            dm.setLiveRoomListener(null)
        }
        liveRoomListener = null
        stopMainVideo()
        videoWheatAdapter?.releaseAllVideoStreams()
        super.onDetachedFromWindow()
    }
}
