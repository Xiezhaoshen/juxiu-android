package com.benben.dome.settings;

import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.benben.dome.settings.databinding.ActivityLanguageLikeBinding;
import com.benben.frame.base.event.RefreshLanguageEvent;
import com.benben.basecommon.adapter.ListItemDecoration;
import com.benben.frame.base.manager.AccountManger;
import com.benben.dome.settings.adapter.LanguageLikeAdapter;
import com.benben.dome.settings.bean.LanguageBean;
import com.benben.mvp.BaseMVPActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author : Ben
 * @Time : On 2021/10/7 9:34
 * @Description : 语言切换
 */
public class LanguageLikeActivity extends BaseMVPActivity<ActivityLanguageLikeBinding> {

    private LanguageLikeAdapter mAdapter;
    private String[] languages = {"中文", "English", "français", "español", "língua portuguesa"};
    private String[] locals = {"zh", "en", "fr", "es", "pt"};

    private LanguageBean curBean;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_language_like;
    }

    @Override
    protected void onInitView() {
        tvRightTitle.setVisibility(View.VISIBLE);
        tvRightTitle.setText(getString(R.string.string_ok));
        mBinding.rcvLanguage.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new LanguageLikeAdapter();
        mBinding.rcvLanguage.addItemDecoration(new ListItemDecoration(this, ListItemDecoration.VERTICAL));
        mBinding.rcvLanguage.setAdapter(mAdapter);

        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                LanguageBean bean = (LanguageBean) adapter.getData().get(position);
                curBean = bean;
                mAdapter.setSelectLanguage(position);
            }
        });

        setLanguageList();
    }

    @Override
    protected void onEvent() {
        click(tvRightTitle,o -> {
            if (curBean != null) {
                AccountManger.getInstance().setLanguageLike(curBean.local);
                AccountManger.getInstance().setLanguageLikeName(curBean.name);
                EventBus.getDefault().post(new RefreshLanguageEvent(0));
            }
        });
    }


    /**
     *
     */
    public void setLanguageList() {
        List<LanguageBean> list = new ArrayList<>();
        for (int i = 0; i < languages.length; i++) {
            LanguageBean bean = new LanguageBean();
            bean.name = languages[i];
            bean.local = locals[i];
            if (TextUtils.equals(AccountManger.getInstance().getLanguageLike(), locals[i])) {
                bean.isSelect = true;
                curBean = bean;
            }
            list.add(bean);
        }

        mAdapter.addNewData(list);
    }
}
