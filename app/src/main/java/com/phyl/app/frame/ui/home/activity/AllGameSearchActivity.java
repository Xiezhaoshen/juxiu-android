package com.phyl.app.frame.ui.home.activity;

import static com.benben.basecommon.bean.MessageEvent.REFRESH_GAME_LIST;

import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.GameCategoriesBean;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.ActivityGameSearchBinding;
import com.phyl.app.frame.ui.home.activity.adapter.SearchGameAdapter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * 搜索游戏
 */
public class AllGameSearchActivity extends BaseMVPActivity<ActivityGameSearchBinding> {

    private SearchGameAdapter searchGameAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_game_search;
    }

    @Override
    protected void onInitView() {
        initRecyclerView();
    }

    private void initRecyclerView() {
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.top = SizeUtils.dp2px(12);
            }
        });
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, 18, false));

        searchGameAdapter = new SearchGameAdapter();
        mBinding.recyclerView.setAdapter(searchGameAdapter);
        searchGameAdapter.setOnItemClickListener((adapter, view, position) -> {
            GameCategoriesBean item = searchGameAdapter.getItem(position);
            String id = item.getId();
            EventBus.getDefault().post(new MessageEvent<>(REFRESH_GAME_LIST, id));
            finish();
        });
        mBinding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String keyWords = s.toString();
                if (ObjectUtils.isEmpty(keyWords)) {
                    keyWords = "";
                }
                getGameList(keyWords);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        getGameList("");
    }

    @Override
    protected void onEvent() {

    }

    private void getGameList(String keyWords) {
        ProRequest.get(this)
                .addParam("name", keyWords)
                .setUrl(BaseRequestApi.URL_GAME_LIST)
                .build()
                .getAsync(new ICallback<List<GameCategoriesBean>>(false) {
                    @Override
                    public void onSuccess(List<GameCategoriesBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        searchGameAdapter.setList(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
