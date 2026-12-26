package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.bean.RelationListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.PlanetRelationAdapter;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.List;

public class PlanetRelationPop extends BottomPopupView {
    private final List<RelationListBean> relationListBeans;
    private RecyclerView recyclerView;
    private PlanetRelationAdapter planetRelationAdapter;

    public PlanetRelationPop(@NonNull Context context, List<RelationListBean> relationListBeans) {
        super(context);
        this.relationListBeans = relationListBeans;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_planet_relation;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        findViewById(R.id.tv_cancel).setOnClickListener(v -> dismiss());
        findViewById(R.id.tv_submit).setOnClickListener(v -> setHeartRate());
        recyclerView = findViewById(R.id.recyclerView);
        initAdapter();
    }

    private void setHeartRate() {
        RelationListBean select = planetRelationAdapter.getSelect();
        if (select == null) {
            return;
        }
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("goodFateId", select.getId())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_SET_HEART_RATE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void initAdapter() {
        recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, SizeUtils.dp2px(9), false));
        planetRelationAdapter = new PlanetRelationAdapter();
        planetRelationAdapter.setOnItemClickListener((adapter, view, position) -> planetRelationAdapter.setSelect(position));
        recyclerView.setAdapter(planetRelationAdapter);
        planetRelationAdapter.setList(relationListBeans);
    }
}
