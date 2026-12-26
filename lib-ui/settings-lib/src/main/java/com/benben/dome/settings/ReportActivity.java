package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.dialog.CommonDialog;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.adapter.FeedbackTypeAdapter;
import com.benben.dome.settings.bean.FeedbackTypeBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.databinding.ActivityReport1Binding;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/16
 * Time: 11:40
 * 项目名称：base-demo
 * 类名称：ReportActiviy
 */
@Route(path = RoutePathCommon.ACTIVITY_REPORT)
public class ReportActivity extends BaseMVPActivity<ActivityReport1Binding> implements IUploadView {
    int type;//, 1-举报用户, 2-举报动态, 3-举报直播, 4-举报短视频    举报类型（1-用户 2-房间 3-动态 4-私聊）

    public static void toIntent(Context context, String id, int type, String userID) {
        Intent intent = new Intent(context, ReportActivity.class);
        Bundle bundle1 = new Bundle();
        bundle1.putString("ID", id);
        bundle1.putInt("type", type);
        bundle1.putString("userID", userID);
        intent.putExtras(bundle1);

        context.startActivity(intent);
    }

    private FeedbackTypeAdapter mTypeAdapter;//类型适配器
    UpLoadPresenter upLoadPresenter;
    private HashMap<String, Object> map;
    private int selectorPosition = 0;
    private String userID;
    private String dynamicId;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_report1;
    }

    @Override
    protected void onInitView() {

        dynamicId = getIntent().getStringExtra("ID");
        userID = getIntent().getStringExtra("userID");
        type = getIntent().getIntExtra("type", 0);

        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);

        initType();

    }

    @Override
    protected void onEvent() {
        click(mBinding.tvSubmit, o -> {

            submit();
        });


    }


    private void submit() {
//        String content = mBinding.edtContent.getText().toString().trim();
        String typeId = mTypeAdapter.getItem(selectorPosition).getId();

        if (typeId.isEmpty()) {
            toast("请选择举报类型");
            return;
        }
        map = new HashMap<>();
//        map.put("content", content);
        map.put("reason", typeId);
        map.put("userId", userID);
        map.put("type", type);   //举报类型（1-用户 2-房间 3-动态 4-私聊）
        if (type == 2 || type == 3) {
            map.put("resourceId", dynamicId);
        }

        if (!mBinding.ivSelect.getSelectsImageList().isEmpty()) {
            List<String> selectsImageList = mBinding.ivSelect.getSelectsImageList();
            try {
                upLoadPresenter.upload(selectsImageList, true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            goFeedback(map);
        }

    }


    /**
     * 初始化类型 并添加数据
     */
    private void initType() {
        mBinding.rlvType.setLayoutManager(new GridLayoutManager(ReportActivity.this, 3));
        mTypeAdapter = new FeedbackTypeAdapter(R.layout.item_report_type, false);
        mBinding.rlvType.setAdapter(mTypeAdapter);
        mBinding.rlvType.setItemAnimator(null);
        mTypeAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (selectorPosition == position) {
                    return;
                }
                mTypeAdapter.getData().get(selectorPosition).setChecked(false);
                mTypeAdapter.notifyItemChanged(selectorPosition);
                mTypeAdapter.getData().get(position).setChecked(true);
                mTypeAdapter.notifyItemChanged(position);
                selectorPosition = position;
            }
        });

        getFeedbackType();
    }


    /**
     * 获取投诉建议类型/意见反馈类型
     */
    public void getFeedbackType() {

        HashMap params = new HashMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_REPORT_TYPE, params, new ICallback<List<FeedbackTypeBean>>() {
            @Override
            public void onSuccess(List<FeedbackTypeBean> response) {
                List<FeedbackTypeBean> list = response;
                list.get(0).setChecked(true);
                mTypeAdapter.addNewData(list);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    public void goFeedback(Map<String, Object> params) {

        mPresenter.addPost2(SettingsRequestApi.URL_REPORT1, params, new ICallback<String>(false) {
            @Override
            public void onSuccess(String response) {
                AppDialogUtils.showOneBTDialog("", "提交成功，平台会尽快处理", "确认", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        finish();
                    }
                });
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    public void release() {

    }

    @Override
    public void setUploadPaths(List<String> path) {
        String id = "";
        for (int i = 0; i < path.size(); i++) {
            id = path.get(i) + "," + id;
        }

        id = id.substring(0, id.length() - 1);
        Log.e("ywh", "id---" + id);
        map.put("image", id);
        goFeedback(map);
    }

}
