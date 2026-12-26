package com.benben.room.widget.room.adapter

import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.benben.basecommon.imageload.ImageLoader
import com.benben.bean.RoomSeatBean
import com.benben.frame.base.manager.AccountManger
import com.benben.room.R
import com.benben.room.widget.room.RoomDataManager
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.makeramen.roundedimageview.RoundedImageView
import com.tencent.rtmp.ui.TXCloudVideoView
import com.tencent.trtc.TRTCCloudDef
import com.tencent.trtc.TRTCCloudDef.TRTCAudioVolumeEvaluateParams
import com.tencent.trtc.TRTCCloudDef.TRTCVolumeInfo

class VideoWheatAdapter(
    private var isShowGiftNum: Boolean,
    private var userId: String = AccountManger.getInstance().userId
) :
    BaseQuickAdapter<RoomSeatBean, BaseViewHolder>(R.layout.item_video_wheat) {
    init {
        addChildClickViewIds(R.id.iv_video_status, R.id.iv_video_disconnect, R.id.iv_mic_status)
    }

    override fun convert(
        holder: BaseViewHolder,
        item: RoomSeatBean
    ) {
        val llGiftNum = holder.getView<LinearLayout>(R.id.ll_gift_num)
        llGiftNum.visibility = if (isShowGiftNum) View.VISIBLE else View.GONE
        item.let {
            val ivVideoDisconnect = holder.getView<ImageView>(R.id.iv_video_disconnect)
            val userId = it.userId
            ivVideoDisconnect.visibility = if (userId == this.userId) {
                View.VISIBLE
            } else {
                View.GONE
            }
            val tvName = holder.getView<TextView>(R.id.tv_name)
            tvName.text = it.nickname
            val tvGiftNum = holder.getView<TextView>(R.id.tv_gift_num)
            tvGiftNum.text = it.giftNum.toString()

            val open: Int
            val isCamera: Int
            // 本人图标/推流认 Manager，与底部 ivCarme/ivMic 对齐（首次连麦 barley 常脏）
            if (this.userId == item.userId) {
                val mgr = RoomDataManager.getInstance()
                open = if (mgr.isOpenMic) 1 else 0
                isCamera = if (mgr.isOpenCamera) 1 else 0
                item.isOpen = open
                item.isCamera = isCamera
            } else {
                open = it.isOpen
                isCamera = it.isCamera
            }
            val ivMicStatus = holder.getView<ImageView>(R.id.iv_mic_status)
            val ivVideoStatus = holder.getView<ImageView>(R.id.iv_video_status)
            ivMicStatus.setImageResource(
                if (open == 1) {
                    R.mipmap.ic_video_wheat_mic_open
                } else {
                    R.mipmap.ic_video_wheat_mic_close
                }
            )
            ivVideoStatus.isSelected = isCamera == 1
            ivVideoStatus.visibility = if (this.userId == item.userId) {
                View.VISIBLE
            } else {
                View.GONE
            }
            val avatar = it.avatar
            val ivAvatar = holder.getView<RoundedImageView>(R.id.iv_avatar)
            ImageLoader.loadNetImage(
                holder.itemView.context,
                avatar,
                R.mipmap.ava_default,
                ivAvatar
            )
        }
        // 绑定视频流：自己启动本地预览，他人订阅远端视频
        bindVideoStream(holder, item)
    }

    /**
     * 绑定视频流：区分自己和他人，避免对所有麦位都调用 startRemoteView
     * 仅在 isCamera == 1 时启动视频，否则跳过
     */
    private fun bindVideoStream(holder: BaseViewHolder, item: RoomSeatBean) {

        val txCloudVideoView = holder.getView(R.id.txCloudVideoView) as TXCloudVideoView
        val cloud = RoomDataManager.getInstance().cloud ?: return
        val trtcRenderParams = TRTCCloudDef.TRTCRenderParams().apply {
            rotation = TRTCCloudDef.TRTC_VIDEO_ROTATION_0
            fillMode = TRTCCloudDef.TRTC_VIDEO_RENDER_MODE_FILL
            mirrorType = TRTCCloudDef.TRTC_VIDEO_MIRROR_TYPE_AUTO
        }
        if (item.userId == this.userId) {
            val mgr = RoomDataManager.getInstance()
            val isCamera = mgr.isOpenCamera
            val isOpen = mgr.isOpenMic
            item.isCamera = if (isCamera) 1 else 0
            item.isOpen = if (isOpen) 1 else 0
            // 自己：先切换角色再启动本地预览，否则 Audience 角色无法正常推流/显示画面
            val params = TRTCAudioVolumeEvaluateParams()
            params.enableSpectrumCalculation = false
            params.enableVadDetection = true
            params.interval = 600
            cloud.enableAudioVolumeEvaluation(true, params)
            cloud.switchRole(TRTCCloudDef.TRTCRoleAnchor)
            cloud.setLocalRenderParams(trtcRenderParams)
            if (isCamera) {
                cloud.startLocalPreview(true, txCloudVideoView)
            } else {
                cloud.stopLocalPreview()
            }
            txCloudVideoView.visibility = if (isCamera) View.VISIBLE else View.GONE
            if (isOpen) {
                cloud.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC)
            } else {
                cloud.stopLocalAudio()
            }
        } else {
            // 他人：订阅远端大流
            cloud.setRemoteRenderParams(
                item.userId,
                TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG,
                trtcRenderParams
            )
            cloud.startRemoteView(
                item.userId,
                TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG,
                txCloudVideoView
            )
        }
    }

    override fun convert(holder: BaseViewHolder, item: RoomSeatBean, payloads: List<Any>) {
        if (payloads.contains("updateInfo")) {
            val tvGiftNum = holder.getView<TextView>(R.id.tv_gift_num)
            tvGiftNum.text = item.giftNum.toString()
        } else if (payloads.contains("isShowAperture")) {
            val ivMicStatus = holder.getView<ImageView>(R.id.iv_mic_status)
            ivMicStatus.setImageResource(
                if (item.isShowAvatarAperture && item.isOpen == 1) {
                    R.mipmap.ic_video_wheat_tips
                } else {
                    if (item.isOpen == 1) {
                        R.mipmap.ic_video_wheat_mic_open
                    } else {
                        R.mipmap.ic_video_wheat_mic_close
                    }
                }
            )
        } else if (payloads.contains("isShowGift")) {
            val llGiftNum = holder.getView<LinearLayout>(R.id.ll_gift_num)
            llGiftNum.visibility = if (isShowGiftNum) View.VISIBLE else View.GONE
        } else if (payloads.contains("isOpenMic")) {
            val open = if (item.userId == this.userId) {
                val o = if (RoomDataManager.getInstance().isOpenMic) 1 else 0
                item.isOpen = o
                o
            } else {
                item.isOpen
            }
            val ivMicStatus = holder.getView<ImageView>(R.id.iv_mic_status)
            ivMicStatus.setImageResource(
                if (open == 1) {
                    R.mipmap.ic_video_wheat_mic_open
                } else {
                    R.mipmap.ic_video_wheat_mic_close
                }
            )
        } else if (payloads.contains("updateCamera")) {
            val cloud = RoomDataManager.getInstance().cloud ?: return
            val txCloudVideoView = holder.getView(R.id.txCloudVideoView) as TXCloudVideoView
            if (item.userId == this.userId) {
                val openCamera = RoomDataManager.getInstance().isOpenCamera
                item.isCamera = if (openCamera) 1 else 0
                if (openCamera) {
                    cloud.startLocalPreview(true, txCloudVideoView)
                    cloud.muteLocalVideo(TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG, false)
                } else {
                    cloud.stopLocalPreview()
                    cloud.muteLocalVideo(TRTCCloudDef.TRTC_VIDEO_STREAM_TYPE_BIG, true)
                }
                if (RoomDataManager.getInstance().isOpenMic) {
                    cloud.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC)
                } else {
                    cloud.stopLocalAudio()
                }
            }
            txCloudVideoView.visibility = if (item.isCamera == 1) View.VISIBLE else View.GONE
            val ivVideoStatus = holder.getView<ImageView>(R.id.iv_video_status)
            ivVideoStatus.isSelected = item.isCamera == 1
        }
    }

    /**
     * 音量状态
     */
    fun isShowAvatarAperture(items: ArrayList<TRTCVolumeInfo>) {
        for (item in items) {
            val userId = item.userId
            val volume = item.volume
            for (i in data.indices) {
                val roomSeatBean = data[i]
                if (userId == roomSeatBean.userId) {
                    roomSeatBean.isShowAvatarAperture = volume >= 20
                    notifyItemChanged(i, "isShowAperture")
                    break
                }
            }
        }
    }

    /**
     * 更新礼物值（入参勿命名 data：会遮蔽 Adapter.data，导致只改 IM 列表、连麦条 UI 不刷）
     */
    fun setWheatInfo(wheatList: List<RoomSeatBean>) {
        for (datum in wheatList) {
            val wheatId = datum.id
            for (dataItem in data) {
                if (wheatId == dataItem.id) {
                    dataItem.giftNum = datum.giftNum
                    dataItem.boundExpireTime = datum.boundExpireTime
                    dataItem.boundUserId = datum.boundUserId
                    dataItem.boundUserName = datum.boundUserName
                    break
                }
            }
        }
        notifyItemRangeChanged(0, data.size, "updateInfo")
    }


    /**
     * ViewHolder 回收时停止对应视频流，避免画面残留和内存泄漏。
     * 本人 recycle 不停本地预览，否则滚动连麦条会黑屏/断上行。
     */
    override fun onViewRecycled(holder: BaseViewHolder) {
        super.onViewRecycled(holder)
        val position = holder.bindingAdapterPosition
        if (position < 0 || position >= data.size) {
            return
        }
        val item = data[position]
        if (item.userId == this.userId) {
            return
        }
        val cloud = RoomDataManager.getInstance().cloud ?: return
        cloud.stopRemoteView(item.userId)
    }

    /**
     * 停止所有麦位的视频流（用于最小化、销毁等场景）
     * 特别注意：会停止当前用户的本地预览和他人的远端视频
     */
    fun releaseAllVideoStreams() {
        val cloud = RoomDataManager.getInstance().cloud ?: return
        for (item in data) {
            if (item.userId == this.userId) {
                cloud.stopLocalPreview()
            } else {
                cloud.stopRemoteView(item.userId)
            }
        }
    }

    /**
     * 是否显示礼物值
     *
     * @param isShowGiftNum
     */
    fun setShowGiftNum(isShowGiftNum: Boolean) {
        this.isShowGiftNum = isShowGiftNum
        notifyItemRangeChanged(0, data.size, "isShowGiftNum")
    }

    // ========== 上下麦方法（新增） ==========

    /**
     * 用户上麦：添加新麦位数据并局部刷新
     *
     * @param seatBean 上麦用户的麦位信息
     */
    fun onUserUpWheat(seatBean: RoomSeatBean?) {
        seatBean?.let {
            if (it.userId.isNullOrEmpty()) {
                return
            }
            // 重复上麦保护
            val existPos = findPositionByUserId(it.userId)
            if (existPos >= 0) {
                // 已存在则更新该位置数据
                setData(existPos, it)
                notifyItemChanged(existPos)
                return
            }
            // 追加到末尾
            addData(it)
        }
    }

    /**
     * 根据 userId 更新指定麦位的摄像头开关状态
     * 根据 RoomSeatBean.isCamera 决定启动或停止视频流
     *
     * @param userId 要更新的用户ID
     */
    fun updateCameraByUserId(userId: String) {
        if (userId.isEmpty()) {
            return
        }
        val position = findPositionByUserId(userId)
        if (position < 0 || position >= data.size) {
            return
        }
        // 发送局部刷新，由 convert(payloads) 根据 isCamera 状态决定开关
        notifyItemChanged(position, "updateCamera")
    }

    /**
     * 本人连麦条按 Manager.isOpenCamera 落态（座位记录缺失或 wheatId=-1 时）
     */
    fun applySelfCameraFromManager(open: Boolean) {
        val position = findPositionByUserId(userId)
        if (position < 0 || position >= data.size) {
            return
        }
        data[position].isCamera = if (open) 1 else 0
        notifyItemChanged(position, "updateCamera")
    }

    /**
     * 用户下麦：移除对应麦位并局部刷新
     *
     * @param userId 下麦用户ID
     */
    fun onUserDownWheat(userId: String) {
        if (userId.isEmpty()) {
            return
        }
        // 先停流再清列表：即使 position 已 miss（刷座抢先），本人仍须关本地摄像头/麦
        val cloud = RoomDataManager.getInstance().cloud
        if (userId == this.userId) {
            cloud?.stopLocalPreview()
            cloud?.stopLocalAudio()
            if (!RoomDataManager.getInstance().isSingleLiveRoomHost()) {
                cloud?.switchRole(TRTCCloudDef.TRTCRoleAudience)
            }
        } else {
            cloud?.stopRemoteView(userId)
        }
        val position = findPositionByUserId(userId)
        if (position < 0) {
            return
        }
        removeAt(position)
    }

    /**
     * 根据 userId 查找列表中的位置
     */
    private fun findPositionByUserId(userId: String): Int {
        for (i in data.indices) {
            if (data[i].userId == userId) {
                return i
            }
        }
        return -1
    }

    fun onUserMicStatus(userId: String?, openMic: Boolean) {
        userId?.let {
            data.forEachIndexed { index, bean ->
                if (bean.userId == userId) {
                    bean.isOpen = if (openMic) {
                        1
                    } else {
                        0
                    }
                    notifyItemChanged(index, "isOpenMic")
                    return@forEachIndexed
                }
            }
        }
    }

}