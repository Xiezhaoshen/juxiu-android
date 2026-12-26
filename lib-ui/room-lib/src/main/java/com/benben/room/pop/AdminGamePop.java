package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.room.R;
import com.benben.room.adapter.AdminGameAdapter;
import com.benben.room.bean.GameListBean;
import com.benben.room.widget.room.RoomDataManager;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;

/**
 * 管理员和主播游戏列表
 */
public class AdminGamePop extends BottomPopupView {

    private RecyclerView recyclerView;
    private AdminGameAdapter adminGameAdapter;

    public AdminGamePop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_admin_game_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        findViewById(R.id.iv_close).setOnClickListener(v -> dismiss());
        recyclerView = findViewById(R.id.recyclerView);
        initAdapter();
        initData();
    }

    private void initData() {
        ArrayList<GameListBean> objects = new ArrayList<>();
        GameListBean gameListBean = new GameListBean();
        GameListBean gameListBean1 = new GameListBean();
        objects.add(gameListBean);
        objects.add(gameListBean1);
        adminGameAdapter.setList(objects);
    }

    private void initAdapter() {
        adminGameAdapter = new AdminGameAdapter();
        recyclerView.setAdapter(adminGameAdapter);
        adminGameAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            GameListBean item = adminGameAdapter.getItem(position);
            if (view.getId() == R.id.iv_switch) {
                adminGameAdapter.notifyItemChanged(position, "update");
            } else if (view.getId() == R.id.iv_game) {
                String id = item.getId();
                switch (id) {
                    case "wk":
                        break;
                    case "lyh":
                        break;
                }
                dismiss();
            }
        });
    }
}
