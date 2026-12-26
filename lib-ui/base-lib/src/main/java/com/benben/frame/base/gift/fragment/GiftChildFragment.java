package com.benben.frame.base.gift.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.frame.base.gift.GiftCategory;
import com.benben.frame.base.gift.GiftListAdapter;
import com.benben.frame.base.gift.SelectionManager;
import com.benben.widget.R;
import com.blankj.utilcode.util.ObjectUtils;

import java.util.ArrayList;

/**
 * 礼物-列表
 */
public class GiftChildFragment extends Fragment implements SelectionManager.OnSelectionChangedListener {
    public ArrayList<GiftCategory.GiftItem> data = new ArrayList<>();
    private GiftListAdapter giftListAdapter;
    private RecyclerView recyclerView;
    private String categoryId;

    public static GiftChildFragment newInstance(ArrayList<GiftCategory.GiftItem> data, String categoryId) {
        Bundle args = new Bundle();
        GiftChildFragment fragment = new GiftChildFragment();
        args.putString("categoryId", categoryId);
        args.putParcelableArrayList("data", data);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gift_child, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        if (getArguments() != null) {
            data = getArguments().getParcelableArrayList("data");
            categoryId = getArguments().getString("categoryId");
        }
        initAdapter();
        return view;
    }


    private void initAdapter() {
        SelectionManager.getInstance().registerListener(this);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        recyclerView.setLayoutManager(gridLayoutManager);
        giftListAdapter = new GiftListAdapter();
        recyclerView.setAdapter(giftListAdapter);
        giftListAdapter.setData(data);
    }

    @Override
    public void onGlobalSelectionChanged(@Nullable GiftCategory.GiftItem oldSelectedItem, GiftCategory.GiftItem newSelectItem) {
        if (giftListAdapter != null) {
            if (ObjectUtils.isNotEmpty(oldSelectedItem) && ObjectUtils.isNotEmpty(newSelectItem))
                if (oldSelectedItem.getId().equals(newSelectItem.getId()) && newSelectItem.getGiftType().equals(categoryId)) {
                    int dataPosition = giftListAdapter.getDataPosition(oldSelectedItem.getId());
                    if (dataPosition == -1) {
                        return;
                    }
                    String count = SelectionManager.getInstance().getCount();
                    String count1 = SelectionManager.getInstance().getCount(count);
                    newSelectItem.setSelect(true);
                    newSelectItem.setCount(SelectionManager.getInstance().getCount());
                    SelectionManager.getInstance().setCount(count1);
                    giftListAdapter.notifyItemChanged(dataPosition, "select");
                    return;
                }
        }
        for (int i = 0; i < giftListAdapter.getItemCount(); i++) {
            GiftCategory.GiftItem item = giftListAdapter.getItem(i);
            String id = item.getId();
            boolean backPack = item.isBackPack();
            if (oldSelectedItem != null) {
                String oldId = oldSelectedItem.getId();
                boolean backPack1 = oldSelectedItem.isBackPack();
                if (id.equals(oldId) && backPack != backPack1) {
                    item.setSelect(false);
                    item.setCount("");
                }
            }
            if (newSelectItem != null) {
                String newId = newSelectItem.getId();
                boolean backPack1 = newSelectItem.isBackPack();
                if (id.equals(newId) && backPack == backPack1) {
                    item.setSelect(true);
                    item.setCount(SelectionManager.getInstance().getCount());
                }
            } else {
                item.setCount("");
                item.setSelect(false);
            }
            giftListAdapter.notifyItemChanged(i, "select");
        }
    }
}
