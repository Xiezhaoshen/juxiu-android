package com.benben.frame.user.activity;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import android.text.TextUtils;
import android.view.View;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.login.adapter.AllCharacterAdapter;
import com.benben.frame.login.adapter.SelectCharacterAdapter;
import com.benben.frame.login.bean.CharacterBean;
import com.benben.frame.user.R;
import com.benben.frame.user.databinding.ActivityCharacterLabelBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CharacterLabelActivity extends BaseMVPActivity<ActivityCharacterLabelBinding> {

    private int type;
    private SelectCharacterAdapter selectCharacterAdapter;
    private AllCharacterAdapter adapter;

    private List<CharacterBean> selectData = new ArrayList<>();
    private UserRequestUtils requestUtils;
    private String tags;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_character_label;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", -1);
        tags = getIntent().getStringExtra("tags");

        initAdapter();
        if (type == 1){
            mBinding.tvTitle.setText("性格标签");
            mBinding.tvSign.setText("性格标签(0/3)");
            mBinding.tvTips.setText("选择性格标签");
        }else if (type == 2) {
            mBinding.tvTitle.setText("兴趣标签");
            mBinding.tvSign.setText("兴趣标签(0/3)");
            mBinding.tvTips.setText("选择兴趣标签");
        } else if (type == 3) {
            mBinding.tvTitle.setText("喜欢的声音");
            mBinding.tvSign.setText("声音标签(0/3)");
            mBinding.tvTips.setText("选择声音标签");
        }

        getList(type);


    }

    private void initAdapter() {
        mBinding.rvSelect.setLayoutManager(new GridLayoutManager(getBaseContext(),3));
        selectCharacterAdapter = new SelectCharacterAdapter();
        mBinding.rvSelect.setAdapter(selectCharacterAdapter);
        selectCharacterAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
                List<CharacterBean> list = selectCharacterAdapter.getData();

                resetData(list.get(i).getValue());
                list.remove(i);
                selectData.remove(i);
                selectCharacterAdapter.notifyItemRemoved(i);

                if (type == 1){
                    mBinding.tvSign.setText("性格标签(" +selectData.size()+
                            "/3)");
                }else if (type == 2) {
                    mBinding.tvSign.setText("兴趣标签(" +selectData.size()+
                            "/3)");
                } else if (type == 3) {
                    mBinding.tvSign.setText("声音标签(" +selectData.size()+
                            "/3)");
                }
            }
        });

        mBinding.rvAll.setLayoutManager(new GridLayoutManager(getBaseContext(),3));
        adapter = new AllCharacterAdapter();
        mBinding.rvAll.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int position) {
                List<CharacterBean> beanList = adapter.getData();
                CharacterBean characterBean = beanList.get(position);
                if (characterBean.isChecked()) {
                    return;
                }
                if (selectData.size() >= 3) {
                    ToastUtils.showShort("最多选择三个");
                    return;
                }
                characterBean.setChecked(true);
                adapter.notifyItemChanged(position);
                selectData.add(characterBean);
                selectCharacterAdapter.setList(selectData);


                if (type == 1){
                    mBinding.tvSign.setText("性格标签(" +selectData.size()+
                            "/3)");
                }else if (type == 2) {
                    mBinding.tvSign.setText("兴趣标签(" +selectData.size()+
                            "/3)");
                } else if (type == 3) {
                    mBinding.tvSign.setText("声音标签(" +selectData.size()+
                            "/3)");
                }
            }
        });


    }

    private void resetData(String value) {
        List<CharacterBean> list = adapter.getData();
        for (int i = 0;i<list.size();i++){
            CharacterBean characterBean =   list.get(i);
            if (characterBean.getValue().equals(value)){
                adapter.getData().get(i).setChecked(false);
                adapter.notifyItemChanged(i);
                return;
            }
        }
    }


    private void getList(int type) {
        String url = "";
        if (type == 1) {
            url = LoginRequestApi.URL_CHARACTER_TAG;
        } else  if (type == 2){
            url = LoginRequestApi.URL_INTEREST;
        }else {
            url = LoginRequestApi.URL_FAVORITE_TAG;
        }
        mPresenter.addGet2(url, new ICallback<List<CharacterBean>>() {

            @Override
            public void onSuccess(List<CharacterBean> response) {


                if (!TextUtils.isEmpty(tags)){
                    String [] tagsList = tags.split(",");
                    for (int i = 0;i<response.size();i++){
                        for (int x = 0;x<tagsList.length;x++){
                            if (response.get(i).getValue().equals(tagsList[x])){
                                CharacterBean characterBean = response.get(i);
                                characterBean.setChecked(true);
                                selectData.add(characterBean);
                            }
                        }
                    }


                    if (type == 1){
                        mBinding.tvSign.setText("性格标签(" +selectData.size()+
                                "/3)");
                    }else if (type == 2) {
                        mBinding.tvSign.setText("兴趣标签(" +selectData.size()+
                                "/3)");
                    } else if (type == 3) {
                        mBinding.tvSign.setText("声音标签(" +selectData.size()+
                                "/3)");
                    }

                }


                adapter.setList(response);
                selectCharacterAdapter.setList(selectData);


            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Override
    protected void onEvent() {
        mBinding.tvSave.setOnClickListener(v -> {
            if (selectData.size()>0){
                editInfo();
            }
        });

        mBinding.imgBack.setOnClickListener(v -> {
            finish();
        });

    }

    private void editInfo() {
        String tags = "";
        for (int i = 0;i <selectData.size();i++){
            tags = selectData.get(i).getValue()+","+tags;
        }

        tags = tags.substring(0,tags.length()-1);
        Map<String, Object> params = new HashMap<>();
        if (type == 1){
            params.put("characterTag",tags);
        }else if (type == 2){
            params.put("interestTag",tags);
        } else if (type == 3) {
            params.put("favoriteSoundTag",tags);
        }
        mPresenter.addJsonPost2(BaseRequestApi.SAVE_USERINFO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort(mPresenter.context.getResources().getString(com.benben.frame.base.R.string.update_success));
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_PERSONAL));
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
            }
        });
    }

}