package com.benben.frame.user.activity;

import android.os.Bundle;
import android.text.InputType;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.dialog.SelectDatePop;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.pop.ChooseProvincePop;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadCosPresenter;
import com.benben.frame.base.utils.StringUtils;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.UserTagAdapter;
import com.benben.frame.user.bean.UserTagListBean;
import com.benben.frame.user.databinding.ActivityPersonalNewBinding;
import com.benben.frame.user.pop.ChooseSexPop;
import com.benben.frame.wallet.activity.OrderPayActivity;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.lxj.xpopup.XPopup;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Route(path = RoutePathCommon.ACTIVITY_USER_NEW)
public class PersonalNewActivity extends BaseMVPActivity<ActivityPersonalNewBinding> implements IUploadView {

    private UpLoadCosPresenter upLoadPresenter;
    private String avatar = "";
    private UserInfo response;
    private UserTagAdapter userTagAdapter;
    private ChooseSexPop chooseSexPop;
    private String sexMoney = "0";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_personal_new;
    }

    @Override
    protected void onInitView() {
        upLoadPresenter = new UpLoadCosPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
        mBinding.rvLabel.addItemDecoration(new EqualSpacingItemDecoration(4, 16, false));
        userTagAdapter = new UserTagAdapter();
        mBinding.rvLabel.setAdapter(userTagAdapter);
        userTagAdapter.setOnItemClickListener((adapter, view, position) -> userTagAdapter.setSelectItem(position));
        initData();
        getSexMoney();
        interestList();
    }

    private void initData() {
        response = AccountManger.getInstance().getUserInfo();
        if (ObjectUtils.isNotEmpty(response)) {
            avatar = response.getAvatar();
            ImageLoader.loadNetImage(PersonalNewActivity.this, avatar, R.mipmap.ava_default, mBinding.ivUserAvatar);

            String signature = response.getSignature();
            mBinding.tvIntroduction.setText(signature);

            String nickname = response.getNickname();
            mBinding.tvNickName.setRightText(nickname);

            int sex = response.getSex();
            mBinding.tvSex.setRightText(sex == 1 ? "男" : "女");

            String homeProvince = ObjectUtils.isEmpty(response.getProvinceName()) ? "未知" : response.getProvinceName();
            mBinding.tvLocation.setRightText(homeProvince);
            //身高
            String stature = ObjectUtils.isEmpty(response.getStature()) ? "" : response.getStature();
            mBinding.tvHeight.setRightText(stature);
            //星座
            String brithDay = ObjectUtils.isEmpty(response.getBirthday()) ? "" : response.getBirthday();
            mBinding.tvConstellation.setRightText(brithDay);
            //体重
            String weight = ObjectUtils.isEmpty(response.getWeight()) ? "" : response.getWeight();
            mBinding.tvWeight.setRightText(weight);
            //擅长
            String speciality = ObjectUtils.isEmpty(response.getSpeciality()) ? "" : response.getSpeciality();
            mBinding.tvExcel.setRightText(speciality);
        }
    }


    @Override
    protected void onEvent() {
        mBinding.llMusic.setOnClickListener(view -> openActivity(VoiceIntroActivity.class));
        click(mBinding.tvLocation, o -> {
            ChooseProvincePop chooseProvincePop = new ChooseProvincePop(mBinding.getRoot().getContext());
            chooseProvincePop.showPopupWindow();
            chooseProvincePop.setChooseProvinceListener(address -> {
                mBinding.tvLocation.setRightText(address);
                response.setProvinceName(address);
            });
        });
        click(mBinding.tvIntroduction, o -> {
            PersonalProfileActivity.toIntent(this, ObjectUtils.isEmpty(response) ? "" : response.getSignature());
        });
        click(mBinding.ivUserAvatar, o -> {
            showImgSelect();
        });
        click(mBinding.tvNickName, o -> {
            PersonalNameActivity.toIntent(this, ObjectUtils.isEmpty(response) ? "" : response.getNickname(), "昵称");
        });
        mBinding.tvSubmit.setOnClickListener(v -> saveInfo());
        //性别
        mBinding.tvSex.setOnClickListener(v -> {
            chooseSexPop = new ChooseSexPop(v.getContext(), response.getSex() == 1 ? "男" : "女", "0".equals(response.getIsFirstSex()), sexMoney);
            chooseSexPop.setChooseProvinceListener(new ChooseSexPop.ChooseProvinceListener() {
                @Override
                public void selectContent(String sex) {
                    mBinding.tvSex.setRightText(sex);
                    response.setSex("男".equals(sex) ? 1 : 2);
                }

                @Override
                public void pay(String money, String sex) {
                    Bundle bundle = new Bundle();
                    bundle.putString("money", money);
                    bundle.putString("sex", sex);
                    bundle.putInt("type", 2);
                    OrderPayActivity.toIntent(PersonalNewActivity.this, money, "", 2, "男".equals(sex) ? 1 : 2);
                }
            });
            chooseSexPop.showPopupWindow();
        });
        //生日
        mBinding.tvConstellation.setOnClickListener(v -> {
            SelectDatePop selectDatePop = new SelectDatePop(v.getContext(), date -> {
                mBinding.tvConstellation.setRightText(date);
                response.setBirthday(date);
            });
            new XPopup.Builder(v.getContext()).enableDrag(false).asCustom(selectDatePop).show();
        });
        //身高
        mBinding.tvHeight.setOnClickListener(v -> AppDialogUtils.showInputTwoDialog("身高", "请输入您的身高（cm）", response.getStature(), "取消", "确定", InputType.TYPE_CLASS_NUMBER, 3, content -> {
            response.setStature(content);
            mBinding.tvHeight.setRightText(content);
        }));
        //体重
        mBinding.tvWeight.setOnClickListener(v -> AppDialogUtils.showInputTwoDialog("体重", "请输入您的体重（kg）", response.getWeight(), "取消", "确定", InputType.TYPE_CLASS_NUMBER, 3, content -> {
            response.setWeight(content);
            mBinding.tvWeight.setRightText(content);
        }));
        //擅长
        mBinding.tvExcel.setOnClickListener(v -> AppDialogUtils.showInputTwoDialog("擅长", "请输入您擅长的内容", response.getSpeciality(), "取消", "确定", -1, 10, content -> {
            response.setSpeciality(content);
            mBinding.tvExcel.setRightText(content);
        }));
    }

    private String getTimeString(int month) {
        return (month >= 10 ? "" : "0") + month;
    }

    /**
     * @return void
     * @author yangxin
     * @description 显示图片选择
     * @createTime 2021/6/3 13:47
     * @version 1.0
     */
    private void showImgSelect() {
        AppDialogUtils.selectorHeadPicture(this, new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> pathList) {
                List<String> pictureStrList = PictureSelectorTools.getPictureStrList(pathList);
                //封装的图片请求
                if (!pictureStrList.isEmpty()) {
                    String headImg = pictureStrList.get(0);
                    List<String> strings = new ArrayList<>();
                    strings.add(headImg);
                    upLoadPresenter.upload(strings);
                    ImageLoaderUtils.display(getBaseContext(), mBinding.ivUserAvatar, headImg);
                }
            }

            @Override
            public void onCancel() {

            }
        });

    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.REFRESH_NAME) {
            String name = (String) event.getData();
            mBinding.tvNickName.setRightText(name);
            response.setNickname(name);
        }
        if (event.getType() == MessageEvent.REFRESH_SIGN) {
            String name = (String) event.getData();
            mBinding.tvIntroduction.setText(name);
            response.setSignature(name);
        }
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Override
    public void setUploadPaths(List<String> path) {
        avatar = path.get(0);
    }

    private void saveInfo() {
        if (response != null) {
            Map<String, Object> params = getMapParams();
            mPresenter.addPost2(BaseRequestApi.URL_EDIT_USER_INFO, params, new ICallback<String>() {
                @Override
                public void onSuccess(String response) {
                    getUserInfo(true);

                }

                @Override
                public void onFail(String errorCode, String errorMsg) {

                }
            });
        }
    }

    private void getUserInfo(boolean isShowLoading) {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", AccountManger.getInstance().getUserInfo().getUserId());
        mPresenter.addGet2(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER, params, new ICallback<UserInfo>(isShowLoading) {
            @Override
            public void onSuccess(UserInfo bean) {
                toast("保存成功");
                AccountManger.getInstance().setUserInfo(bean);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void interestList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", 1);
        params.put("pageSize", 99);
        mPresenter.addGet2(BaseRequestApi.URL_INTEREST_LIST, params, new ICallback<ListBean<UserTagListBean>>() {
            @Override
            public void onSuccess(ListBean<UserTagListBean> bean) {
                List<UserTagListBean> rows = bean.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                String interestTagIds = response.getInterestTagIds();
                if (ObjectUtils.isNotEmpty(rows) && ObjectUtils.isNotEmpty(interestTagIds)) {
                    String[] split = interestTagIds.split(",");
                    for (String s : split) {
                        for (UserTagListBean userTagListBean : rows) {
                            if (s.equals(userTagListBean.getId())) {
                                userTagListBean.setSelect(true);
                            }
                        }
                    }
                }
                userTagAdapter.setList(rows);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private @NonNull Map<String, Object> getMapParams() {
        String nickName = mBinding.tvNickName.getRightText();
        String signature = mBinding.tvIntroduction.getText().toString();
        String sex = mBinding.tvSex.getRightText();
        List<UserTagListBean> selectItem = userTagAdapter.getSelectItem();
        response.setSex("男".equals(sex) ? 1 : 2);
        response.setNickname(nickName);
        response.setSignature(signature);
        Map<String, Object> params = new HashMap<>();
        params.put("avatar", avatar);
        params.put("signature", signature);
        params.put("nickname", nickName);
        params.put("birthday", response.getBirthday());
        params.put("sex", response.getSex());
        params.put("provinceName", response.getProvinceName());
        params.put("cityName", response.getCityName());
        params.put("countyName", response.getCountyName());
        params.put("detailedAddress", response.getDetailedAddress());
        params.put("dimensionality", response.getDimensionality());
        params.put("longitude", response.getLongitude());
        params.put("speciality", response.getSpeciality());
        params.put("stature", response.getStature());
        params.put("weight", response.getWeight());
        if (ObjectUtils.isNotEmpty(selectItem)) {
            List<String> list = new ArrayList<>();
            for (UserTagListBean userTagListBean : selectItem) {
                String id = userTagListBean.getId();
                list.add(id);
            }
            String ids = StringUtils.listToString(list);
            params.put("interestTagIds", ids);
        }
        return params;
    }

    private void getSexMoney() {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", "sexMoney")
                .addParam("configGroup", "sexMoney")
                .build().getAsync(new ICallback<ConfigByGroupBean>(false) {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        sexMoney = response.getConfigValue();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void messageEvent(MessageEvent event) {
        if (event.getType() == MessageEvent.PAY_SEX_SUCCESS) {
            if (chooseSexPop != null) {
                chooseSexPop.dismiss();
                chooseSexPop = null;
            }
            int data = (int) event.getData();
            UserInfo userInfo = AccountManger.getInstance().getUserInfo();
            userInfo.setSex(data);
            AccountManger.getInstance().setUserInfo(userInfo);
            initData();
            ToastUtils.showShort("修改成功");
        }
    }
}
