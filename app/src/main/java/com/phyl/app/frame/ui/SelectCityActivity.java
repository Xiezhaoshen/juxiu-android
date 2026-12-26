package com.phyl.app.frame.ui;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.amap.api.location.AMapLocation;
import com.benben.basecommon.bean.MessageEvent;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.utils.LocationUtils;
import com.phyl.app.frame.bean.HotCityBean;
import com.phyl.app.frame.bean.RecentlyCityBean;
import com.phyl.app.databinding.ActivitySelectCityBinding;
import com.phyl.app.frame.ui.home.fragment.adapter.RecentlyCityAdapter;
import com.phyl.app.frame.ui.home.fragment.utils.JSONUtils;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.LogUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.gson.Gson;
import com.tencent.qcloud.tuicore.util.SPUtils;
import com.tencent.qcloud.tuikit.timcommon.component.CustomLinearLayoutManager;
import com.tencent.qcloud.tuikit.timcommon.util.ScreenUtil;
import com.tencent.qcloud.tuikit.tuicontact.bean.ContactItemBean;
import com.tencent.qcloud.tuikit.tuicontact.component.indexlib.suspension.SuspensionDecoration;
import com.tencent.qcloud.tuikit.tuicontact.minimalistui.widget.ContactAdapter;
import com.tencent.qcloud.tuikit.tuicontact.minimalistui.widget.ContactListView;

import org.greenrobot.eventbus.EventBus;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SelectCityActivity extends BaseMVPActivity<ActivitySelectCityBinding> {


    private ContactAdapter mAdapter;
    private SuspensionDecoration mDecoration;
    private List<ContactItemBean> mData;

    private List<ContactItemBean> localItems = new ArrayList<>();
    private RecentlyCityAdapter adapter;
    private RecentlyCityAdapter hotAdapter;

    private ContactItemBean locationItemBean;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_city;
    }

    @Override
    protected void onInitView() {
        initCityList();
        initEidt();

        Gson gson = new Gson();
        String localCity = SPUtils.getInstance().getString("localCity");
        RecentlyCityBean recentlyCityBean1 = gson.fromJson(localCity, RecentlyCityBean.class);
        if (recentlyCityBean1 != null) {
            localItems = recentlyCityBean1.getList();
        }
        initAdapter();

        initHotAdapter();

        getLocationCity();


        getHotCity();
    }

    private void initHotAdapter() {
        mBinding.rvHot.setLayoutManager(new GridLayoutManager(getBaseContext(), 3));
        hotAdapter = new RecentlyCityAdapter();
        mBinding.rvHot.setAdapter(hotAdapter);
        hotAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                ContactItemBean contactItemBean = hotAdapter.getData().get(position);
                Gson gson = new Gson();
                boolean isExit = getIsExit(localItems, contactItemBean);
                if (!isExit) {
                    if (localItems.size() >= 3) {
                        localItems.remove(2);
                    }
                    localItems.add(contactItemBean);
                    RecentlyCityBean recentlyCityBean = new RecentlyCityBean();
                    recentlyCityBean.setList(localItems);
                    String json = gson.toJson(recentlyCityBean);
                    SPUtils.getInstance().put("localCity", json);
                }


                String city = gson.toJson(contactItemBean);
                SPUtils.getInstance().put("selectcity", city);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_CITY));
                SelectCityActivity.this.finish();
            }
        });
    }

    private boolean getIsExit(List<ContactItemBean> localItems, ContactItemBean contactItemBean) {
        for (int i = 0; i < localItems.size(); i++) {
            if (localItems.get(i).getName().equals(contactItemBean.getName())) {
                return true;
            }
        }
        return false;
    }

    private void getHotCity() {
        HashMap hashMap = new HashMap<>();
        hashMap.put("pageNo", 1);
        hashMap.put("pageSize", 3);
        mPresenter.addGet2(BaseRequestApi.URL_HOT_CITY, hashMap, new ICallback<HotCityBean>() {
            @Override
            public void onSuccess(HotCityBean response) {
                List<ContactItemBean> itemBeans = response.getRecords();
                hotAdapter.setList(itemBeans);


            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void getLocationCity() {


        LocationUtils.getInstance().getLocation(new LocationUtils.OnLocationListener() {
            @Override
            public void onLocationChanged(AMapLocation aMapLocation) {
                double latitude = aMapLocation.getLatitude();//获取纬度
                double longitude = aMapLocation.getLongitude();//获取经度
                String city = aMapLocation.getCity();

                mBinding.tvLocation.setText("当前城市：" + city);
                locationItemBean = new ContactItemBean();
                locationItemBean.setName(city);
                locationItemBean.setLat(latitude);
                locationItemBean.setLng(longitude);


            }


            @Override
            public void onDenied() {
            }
        }, false);


    }

    private void initCityList() {
        String JsonData = getJson(SelectCityActivity.this, "province.json");//获取assets目录下的json文件数据
        mData = JSONUtils.getListFormObj(JsonData, ContactItemBean.class);

        CustomLinearLayoutManager mManager = new CustomLinearLayoutManager(this);
        mBinding.contactMemberList.setLayoutManager(mManager);
        mAdapter = new ContactAdapter(mData);
        mBinding.contactMemberList.setAdapter(mAdapter);
        mDecoration = new SuspensionDecoration(this, mData);
        mDecoration.setColorTitleBg(getResources().getColor(R.color.future_surface));
        mDecoration.setColorTitleFont(getResources().getColor(R.color.future_text_primary));
        mDecoration.setTitleHeight(ScreenUtil.dip2px(44));
        mDecoration.setShowLine(false);
        mBinding.contactMemberList.addItemDecoration(mDecoration);
        mBinding.contactMemberList.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                int lastCompletelyVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                if (lastCompletelyVisibleItemPosition == layoutManager.getItemCount() - 1) {
                    //                    if (presenter.getNextSeq() > 0) {
                    //                        presenter.loadGroupMemberList(groupId);
                    //                    }
                }
            }
        });

        mBinding.contactIndexBar.setPressedShowTextView(mBinding.contactTvSideBarHint).setNeedRealIndex(false).setLayoutManager(mManager);

        mBinding.contactLoadingBar.setVisibility(View.GONE);
        mAdapter.setDataSource(mData);
        mBinding.contactIndexBar.setSourceDatas(mData).invalidate();
        mDecoration.setDatas(mData);


        mAdapter.setOnItemClickListener(new ContactListView.OnItemClickListener() {
            @Override
            public void onItemClick(int position, ContactItemBean contact) {
                Log.e("ywh", "contact----" + contact.getName());

                Gson gson = new Gson();
                boolean isExit = getIsExit(localItems, contact);
                if (!isExit) {
                    if (localItems.size() >= 3) {
                        localItems.remove(2);
                    }
                    localItems.add(contact);
                    RecentlyCityBean recentlyCityBean = new RecentlyCityBean();
                    recentlyCityBean.setList(localItems);
                    String json = gson.toJson(recentlyCityBean);
                    SPUtils.getInstance().put("localCity", json);
                }

                String city = gson.toJson(contact);
                SPUtils.getInstance().put("selectcity", city);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_CITY));
                SelectCityActivity.this.finish();

            }
        });


    }

    private void initAdapter() {
        mBinding.rvCity.setLayoutManager(new GridLayoutManager(getBaseContext(), 3));
        adapter = new RecentlyCityAdapter();
        mBinding.rvCity.setAdapter(adapter);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int position) {
                ContactItemBean contactItemBean = adapter.getData().get(position);
                Gson gson = new Gson();
                String city = gson.toJson(contactItemBean);
                SPUtils.getInstance().put("selectcity", city);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_CITY));
                SelectCityActivity.this.finish();
            }
        });

        if (localItems != null) {
            adapter.setList(localItems);
        }
    }

    private void initEidt() {
        mBinding.tvLocation.setOnClickListener(v -> {

            if (locationItemBean != null) {
                Gson gson = new Gson();
                String cityBean = gson.toJson(locationItemBean);
                SPUtils.getInstance().put("selectcity", cityBean);

                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_CITY));
                SelectCityActivity.this.finish();
                return;
            }


            LocationUtils.getInstance().getLocation(new LocationUtils.OnLocationListener() {
                @Override
                public void onLocationChanged(AMapLocation aMapLocation) {
                    double latitude = aMapLocation.getLatitude();//获取纬度
                    double longitude = aMapLocation.getLongitude();//获取经度
                    String city = aMapLocation.getCity();

                    mBinding.tvLocation.setText("当前城市：" + city);
                    ContactItemBean contactItemBean = new ContactItemBean();
                    contactItemBean.setName(city);
                    contactItemBean.setLat(latitude);
                    contactItemBean.setLng(longitude);

                    Gson gson = new Gson();
                    String cityBean = gson.toJson(contactItemBean);

                    SPUtils.getInstance().put("selectcity", cityBean);

                    EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_CITY));
                    SelectCityActivity.this.finish();

                }


                @Override
                public void onDenied() {
                }
            }, false);
        });
        mBinding.tvSearch.setOnClickListener(v -> {
            String content = mBinding.etContent.getText().toString();

            setSearch(content);

        });


        mBinding.etContent.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                boolean handled = false;
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    //开始搜索
                    handled = true;

                    /*隐藏软键盘*/
                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    if (inputMethodManager.isActive()) {
                        inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                    }
                    String searchContent = v.getText().toString().trim();
                    setSearch(searchContent);
                }
                return handled;
            }
        });
    }

    private void setSearch(String content) {
        if (TextUtils.isEmpty(content)) {
            mBinding.contactLoadingBar.setVisibility(View.GONE);
            mAdapter.setDataSource(mData);
            mBinding.contactIndexBar.setSourceDatas(mData).invalidate();
            mDecoration.setDatas(mData);
            return;
        }


        List<ContactItemBean> list = new ArrayList<>();
        for (int i = 0; i < mData.size(); i++) {
            ContactItemBean contactItemBean = mData.get(i);
            if (contactItemBean.getName().contains(content)) {
                list.add(contactItemBean);
            }
        }
        if (list == null || list.isEmpty() || list.size() == 0) {
            LogUtils.e("notFoundTip");
            mBinding.notFoundTip.setVisibility(View.VISIBLE);
        } else {
            mBinding.notFoundTip.setVisibility(View.GONE);
        }

        mBinding.contactLoadingBar.setVisibility(View.GONE);
        mAdapter.setDataSource(list);
        mBinding.contactIndexBar.setSourceDatas(list).invalidate();
        mDecoration.setDatas(list);


    }

    @Override
    protected void onEvent() {
        mBinding.imgBack.setOnClickListener(v -> {
            finish();
        });
    }


    public String getJson(Context context, String fileName) {

        StringBuilder stringBuilder = new StringBuilder();
        try {
            AssetManager assetManager = context.getAssets();
            BufferedReader bf = new BufferedReader(new InputStreamReader(assetManager.open(fileName)));
            String line;
            while ((line = bf.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return stringBuilder.toString();
    }
}
