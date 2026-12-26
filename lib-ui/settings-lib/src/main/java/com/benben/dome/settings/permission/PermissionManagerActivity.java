package com.benben.dome.settings.permission;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.Base.BaseBindingActivity;
import com.benben.dome.settings.R;
import com.benben.dome.settings.SettingActivity;
import com.benben.dome.settings.databinding.ActivityPermissionManagerBinding;
import com.benben.dome.settings.permission.adapter.PermissionManagerAdapter;
import com.benben.dome.settings.permission.bean.PermissionItem;
import com.benben.frame.base.RoutePathCommon;
import com.benben.mvp.BaseMVPActivity;
import com.benben.utils.PerMissionMannger;
import com.benben.utils.PermissionToolUtils;
import com.hjq.permissions.OnPermissionCallback;

import java.util.ArrayList;
import java.util.List;
@Route(path = RoutePathCommon.ACTIVITY_PERMISSION)
public class PermissionManagerActivity extends BaseMVPActivity< ActivityPermissionManagerBinding> {

    public static void newInstance(Context context) {
        Intent intent = new Intent(context, PermissionManagerActivity.class);
        context.startActivity(intent);
    }



    @Override
    protected int onLayoutId() {
        return R.layout.activity_permission_manager;
    }

    @Override
    protected void onInitView() {
        //onBackPressed();
        initRvAndAdapter();
    }

    @Override
    protected void onEvent() {

    }

    private PermissionManagerAdapter mAdapter;


    @Override
    protected void onResume() {
        super.onResume();
        mAdapter.notifyDataSetChanged();
    }

    private void initRvAndAdapter() {
        mAdapter = new PermissionManagerAdapter();
        mBinding.rv.setLayoutManager(new LinearLayoutManager(this));
        mBinding.rv.setAdapter(mAdapter);
        mAdapter.addNewData(getData());

        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            PermissionItem item = mAdapter.getItem(position);
            boolean isGranted = PermissionToolUtils.isGranted(this,item.getPermissionGroup());
            if (!isGranted) {
                //执行申请权
                performRequestPermission(position);
            } else {
                PerMissionMannger.goToSetting(this);
            }
        });
    }


    private void performRequestPermission(int position) {
        PermissionToolUtils.getInstance().requestPermission(this, new OnPermissionCallback() {
            @Override
            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
               mAdapter.getItem(position).setGranted(allGranted);
               mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
               if(doNotAskAgain) PerMissionMannger.goToSetting(PermissionManagerActivity.this);
            }
        },mAdapter.getItem(position).getPermissionGroup());
    }

    private List<PermissionItem> getData() {
        List<PermissionItem> list = new ArrayList<>();

        PermissionItem item1 = new PermissionItem();
        item1.setName(getResources().getString(R.string.prosition_info));
        item1.setDescription(getResources().getString(R.string.prosition_info_alarm));
        item1.setPermissionGroup(PermissionToolUtils.PERMISSION_LOCATION);
        item1.setGranted(PermissionToolUtils.isGranted(this,PermissionToolUtils.PERMISSION_LOCATION));
        list.add(item1);

        PermissionItem item2 = new PermissionItem();
        item2.setName(getResources().getString(R.string.permission_camera));
        item2.setDescription(getResources().getString(R.string.permission_camera_alarm));
        item2.setPermissionGroup(PermissionToolUtils.PERMISSION_CAMERA);
        item2.setGranted(PermissionToolUtils.isGranted(this,PermissionToolUtils.PERMISSION_CAMERA));
        list.add(item2);

        PermissionItem item3 = new PermissionItem();
        item3.setName(getResources().getString(R.string.permission_storage));
        item3.setDescription(getResources().getString(R.string.permission_storage_alarm));
        item3.setPermissionGroup(PermissionToolUtils.PERMISSION_IMAGE_VIDEO);
        item3.setGranted(PermissionToolUtils.isGranted(this,PermissionToolUtils.PERMISSION_IMAGE_VIDEO));
        list.add(item3);
        return list;
    }



}
