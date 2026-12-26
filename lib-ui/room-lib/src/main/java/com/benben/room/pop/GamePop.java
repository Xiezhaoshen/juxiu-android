package com.benben.room.pop;

import android.content.Context;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.frame.base.manager.AccountManger;
import com.benben.room.R;
import com.benben.room.adapter.GameAdapter;
import com.benben.room.bean.GameListBean;
import com.benben.room.widget.room.RoomGameDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;

import java.util.List;

/**
 * 用户端游戏列表弹窗
 */
public class GamePop extends CenterPopupView {

    private final List<GameListBean> response;
    private RecyclerView recyclerView;
    private GameAdapter gameAdapter;

    public GamePop(@NonNull Context context, List<GameListBean> response) {
        super(context);
        this.response = response;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_game_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        recyclerView = findViewById(R.id.recyclerView);
        ImageView ivClose = findViewById(R.id.iv_close);
        ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
        initData();
    }

    private void initData() {
        gameAdapter.setList(response);
    }

    private void initAdapter() {
        gameAdapter = new GameAdapter();
        recyclerView.setAdapter(gameAdapter);
        gameAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            GameListBean item = gameAdapter.getItem(position);
            if (view.getId() == R.id.iv_game) {
                String id = item.getId();
                switch (id) {
                    case "7":
                        break;
                    case "8":

                        break;
                    case "10"://小猫钓鱼
                        break;
                    case "9"://杀鬼子
                        break;
                    default:
                        RoomGameDataManager.getInstance().setGameStart(AccountManger.getInstance().getUserId(), item.getGameId());
                }
                dismiss();
            }
        });
    }
}
