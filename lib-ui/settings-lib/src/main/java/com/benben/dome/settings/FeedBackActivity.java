package com.benben.dome.settings;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.dialog.CommonDialog;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.adapter.FeedbackTypeAdapter;
import com.benben.dome.settings.bean.FeedbackTypeBean;
import com.benben.dome.settings.databinding.ActivityFeedbackBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.ToolBarView;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.tencent.imsdk.v2.V2TIMConversation;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @Author : Ben
 * @Time : On 2021/6/16 16:43
 * @Description : FeedBackActivity
 * 意见反馈
 */
@Route(path = RoutePathCommon.ACTIVITY_FEEDBACK)
public class FeedBackActivity extends BaseMVPActivity<ActivityFeedbackBinding> implements IUploadView {


    private FeedbackTypeAdapter mTypeAdapter;//类型适配器
    UpLoadPresenter upLoadPresenter;
    private HashMap<String, Object> map;
    private int selectorPosition;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_feedback;
    }

    @Override
    protected void onInitView() {
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);

        initType();
        mBinding.bar.setOnRightClick(new ToolBarView.OnToolBarClick() {
            @Override
            public void rightClick() {
                FeedbackRecordActivity.toIntent(FeedBackActivity.this);
            }
        });

        initEdit();

    }

    private void initEdit() {
        mBinding.edtContent.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                String content = editable.toString();
                mBinding.tvNum.setText(content.length() + "/300");
            }
        });
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvSubmit, o -> {
            submit();
        });

        mBinding.bar.setOnRightClick(new ToolBarView.OnToolBarClick() {
            @Override
            public void rightClick() {
                //联系客服
                getConfig();
            }
        });

    }


    private void submit() {
        String content = mBinding.edtContent.getText().toString().trim();
        String phone = mBinding.edtPhone.getText().toString().trim();
        String type = mTypeAdapter.getItem(selectorPosition).getId();

        if (type.isEmpty()) {
            toast(getResources().getString(R.string.please_selector_feedback_type));
            return;
        }
        if (BenBenTools.isStringEmpty(content)) {
            toast(getResources().getString(R.string.please_input_feedback_content));
            return;
        }


        map = new HashMap<>();
        map.put("content", content);
        map.put("type", type);
        if (!BenBenTools.isStringEmpty(phone)) {
            map.put("contact", phone);
        }

        if (!mBinding.ivSelect.getSelectsImageList().isEmpty()) {
            List<String> selectsImageList = mBinding.ivSelect.getSelectsImageList();
            try {
                upLoadPresenter.upload(selectsImageList, false);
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
        mBinding.rlvType.setLayoutManager(new GridLayoutManager(FeedBackActivity.this, 3));
        mTypeAdapter = new FeedbackTypeAdapter(R.layout.item_feedback_type, false);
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
        mPresenter.addGet2(BaseRequestApi.URL_FEEDBACK_TYPE, params, new ICallback<List<FeedbackTypeBean>>() {
            @Override
            public void onSuccess(List<FeedbackTypeBean> response) {
                response.get(0).setChecked(true);
                mTypeAdapter.addNewData(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    public void goFeedback(Map<String, Object> params) {

        mPresenter.addPost2(SettingsRequestApi.URL_FEEDBACK_TO, params, new ICallback<String>(false) {
            @Override
            public void onSuccess(String response) {
                CommonDialog commonDialog = AppDialogUtils.showOneBTDialog(getResources().getString(R.string.alarm),
                        "平台收到反馈后，会尽快进行处理",
                        getResources().getString(R.string.sure), new CommonDialog.OnClickListener() {
                            @Override
                            public void leftOnClick() {

                            }

                            @Override
                            public void rightOnClick() {
                            }
                        });
                commonDialog.setOnDismissListener(dialog -> finish());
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

    public void getConfig() {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "platformKf")
                .addParam("configGroup", "platformKf")
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        if (TextUtils.isEmpty(response.getConfigValue())) {
                            ToastUtils.showShort("暂无客服");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo() == null) {
                            ToastUtils.showShort("未登录，请先登录");
                            return;
                        }
                        if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                            ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                            return;
                        }
                        Bundle bundle1 = new Bundle();
                        bundle1.putString("chatId", response.getConfigValue() + "");
                        bundle1.putString("chatName", response.getTitle());
                        bundle1.putInt("chatType", V2TIMConversation.V2TIM_C2C);
                        bundle1.putInt("isAdmin", 1);
                        openActivity(TUIC2CChatActivity.class, bundle1);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }
}
