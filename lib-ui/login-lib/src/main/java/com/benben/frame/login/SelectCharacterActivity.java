package com.benben.frame.login;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import android.os.Bundle;
import android.view.View;

import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.adapter.AllCharacterAdapter;
import com.benben.frame.login.adapter.SelectCharacterAdapter;
import com.benben.frame.login.bean.CharacterBean;
import com.benben.frame.login.databinding.ActivitySelectCharacterBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.FlowLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 选择性格   选择声音
 */
public class SelectCharacterActivity extends BaseMVPActivity<ActivitySelectCharacterBinding> {

    private int type;
    private SelectCharacterAdapter selectCharacterAdapter;
    private AllCharacterAdapter adapter;

    private List<CharacterBean> selectData = new ArrayList<>();

    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_character;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", -1);

        initAdapter();

        if (type == 1) {
            mBinding.tvSign.setText("声音标签(1/3)");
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
            }
        });

        mBinding.rvAll.setLayoutManager((new GridLayoutManager(getBaseContext(),3)));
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
                    mBinding.tvSign.setText("声音标签（" +
                            selectData.size() +
                            "/3）");
                }else{
                    mBinding.tvSign.setText("性格标签（" +
                            selectData.size() +
                            "/3）");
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
            url = LoginRequestApi.URL_FAVORITE_TAG;
        } else {
            url = LoginRequestApi.URL_CHARACTER_TAG;
        }
        mPresenter.addGet2(url, new ICallback<List<CharacterBean>>() {

            @Override
            public void onSuccess(List<CharacterBean> response) {
                adapter.setList(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Override
    protected void onEvent() {
        mBinding.tvJump.setOnClickListener(v -> {
            if (type == 1){
                routeActivity(RoutePathCommon.ACTIVITY_MAIN);
                finish();
            }else{
                type =1;
                selectData = new ArrayList<>();
                initAdapter();
                mBinding.tvSign.setText("声音标签(1/3)");
                mBinding.tvTips.setText("选择声音标签");
                getList(type);
            }
        });


        mBinding.tvNext.setOnClickListener(v -> {
            if (selectData.size()>0){
                editInfo();
            }else{
                ToastUtils.showShort("请选择标签");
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
            params.put("favoriteSoundTag",tags);
        }else{
            params.put("characterTag",tags);
        }

        mPresenter.addPost2(LoginRequestApi.URL_SAVE_USER_INFO, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                if (type == 1){
                    routeActivity(RoutePathCommon.ACTIVITY_MAIN);
                    finish();
                }else{
                    type =1;
                    selectData = new ArrayList<>();
                    initAdapter();
                    mBinding.tvSign.setText("声音标签(0/3)");
                    mBinding.tvTips.setText("选择声音标签");
                    getList(type);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

}