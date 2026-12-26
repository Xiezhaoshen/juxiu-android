package com.benben.frame.dynamic;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.benben.Base.BaseBindingActivity;
import com.benben.Base.BasePresenter;
import com.benben.frame.dynamic.adapter.AddressPOINearbyAdapter;
import com.benben.frame.dynamic.databinding.ActivitySelectLocation1Binding;
import com.benben.frame.dynamic.databinding.ActivitySelectLocationBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.utils.LocationUtils;
import com.benben.utils.PermissionToolUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.StringUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import org.jetbrains.annotations.NotNull;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class SelectLocationActivity extends BaseMVPActivity<ActivitySelectLocation1Binding> {


    //声明mlocationClient对象
    public AMapLocationClient mlocationClient;
    //声明mLocationOption对象
    public AMapLocationClientOption mLocationOption = null;
    private LocationSource.OnLocationChangedListener mListener;
    private AMap aMap;
    private AMapLocation mAmapLocation;
    private PoiSearch.Query mQuery;
    private PoiSearch mPoiSearch;
    private AddressPOINearbyAdapter mNearbyAdapter;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_location1;
    }

    @Override
    protected void onInitView() {
        PermissionToolUtils.getInstance().requestLocation(ActivityUtils.getTopActivity(), new PermissionToolUtils.OnPermissionListener() {
            @Override
            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                initAddress();
            }

            @Override
            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
            }
        });

        initRecyclerView();


        mBinding.titleBar.imgBack.setOnClickListener(v -> {
            finish();
        });

        mBinding.titleBar.centerTitle.setText("选择地点");

        // 返回键和搜索框统一贴到 12dp 左边距：
        // 公共标题栏给 rl_back 加了 16sp 水平内边距，图标自身又加了 12dp，
        // 可视左边缘实际到 28dp，比搜索框明显靠右。这里把容器内边距清掉，
        // 只保留图标自身的 12dp，两者左边缘就一致了，也更贴近屏幕左边。
        float density = getResources().getDisplayMetrics().density;
        int edge = (int) (12 * density + 0.5f);
        mBinding.titleBar.rlBack.setPadding(0, 0, 0, 0);
        mBinding.titleBar.imgBack.setPadding(
                edge,
                mBinding.titleBar.imgBack.getPaddingTop(),
                edge,
                mBinding.titleBar.imgBack.getPaddingBottom());

    }

    private void initRecyclerView() {

        mBinding.rlvAddress.setLayoutManager(new LinearLayoutManager(SelectLocationActivity.this));
        mNearbyAdapter = new AddressPOINearbyAdapter();
        mBinding.rlvAddress.setAdapter(mNearbyAdapter);
        mNearbyAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                for (int i = 0; i < mNearbyAdapter.getData().size(); i++) {
//                    PoiItem poiItem = mNearbyAdapter.getData().get(i);
//                    poiItem.setIndoorMap(false);
//                }
//                PoiItem poiInfo = mNearbyAdapter.getData().get(position);
//                poiInfo.setIndoorMap(true);
//                mNearbyAdapter.notifyDataSetChanged();
//
//
//                LatLng latLng = new LatLng(poiInfo.getLatLonPoint().getLatitude(), poiInfo.getLatLonPoint().getLongitude());
//
//                //改变可视区域为指定位置
//
//                //CameraPosition4个参数分别为位置，缩放级别，目标可视区域倾斜度，可视区域指向方向(正北逆时针算起，0-360)
//
//                CameraUpdate cameraUpdate = CameraUpdateFactory.newCameraPosition(new CameraPosition(latLng, 18, 0, 30));
//
//                aMap.moveCamera(cameraUpdate);//地图移向指定区域


                PoiItem poiItem = mNearbyAdapter.getData().get(position);
                Intent intent1 = new Intent();
                intent1.putExtra("city", poiItem.getCityName() + "·" + poiItem.getTitle());
                intent1.putExtra("lat", poiItem.getLatLonPoint().getLatitude() + "");
                intent1.putExtra("lon", poiItem.getLatLonPoint().getLongitude() + "");
                intent1.putExtra("provinceName", poiItem.getProvinceName() + "");
                intent1.putExtra("countyName", poiItem.getAdName() + "");
                intent1.putExtra("detailedAddress", poiItem.getSnippet() + "");
                //               第一个参数，结果码，
                setResult(502, intent1);
                finish();
            }
        });

    }

    private void initAddress() {

        AMapLocationClient.updatePrivacyAgree(SelectLocationActivity.this, true);
        AMapLocationClient.updatePrivacyShow(SelectLocationActivity.this, true, true);

        //在activity执行onCreate时执行mapView.onCreate(savedInstanceState)，创建地图
        mBinding.mapView.onCreate(bundle);

        if (aMap == null) {
            aMap = mBinding.mapView.getMap();
            aMap.setOnCameraChangeListener(new AMap.OnCameraChangeListener() {
                @Override
                public void onCameraChange(CameraPosition cameraPosition) {

                }

                @Override
                public void onCameraChangeFinish(CameraPosition cameraPosition) {
                    doSearch(cameraPosition.target);
                }
            });
            aMap.setLocationSource(new LocationSource() {
                @Override
                public void activate(OnLocationChangedListener listener) {
                    mListener = listener;
                    if (mlocationClient == null) {
                        try {
                            mlocationClient = new AMapLocationClient(SelectLocationActivity.this);
                        } catch (Exception e) {
                        }
                        //初始化定位参数
                        mLocationOption = new AMapLocationClientOption();
                        //设置返回地址信息，默认为true
                        mLocationOption.setNeedAddress(true);
                        //设置定位监听
                        mlocationClient.setLocationListener(new AMapLocationListener() {
                            @Override
                            public void onLocationChanged(AMapLocation amapLocation) {

                                mAmapLocation = amapLocation;
                                if (mAmapLocation != null) {
                                    if (mAmapLocation.getErrorCode() == 0) {
                                        LatLng location = new LatLng(mAmapLocation.getLatitude(), mAmapLocation.getLongitude());
                                        // 进来默认定位到当前位置
                                        aMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 17));
                                        // 相机移动会触发 onCameraChangeFinish，那里会拉周边地点
                                        if (mListener != null) {
                                            mListener.onLocationChanged(mAmapLocation);
                                        }

                                        //定位成功回调信息，设置相关消息
                                        mAmapLocation.getLocationType();//获取当前定位结果来源，如网络定位结果，详见定位类型表
                                        mAmapLocation.getLatitude();//获取纬度
                                        mAmapLocation.getLongitude();//获取经度
                                        mAmapLocation.getAccuracy();//获取精度信息
                                        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                        Date date = new Date(mAmapLocation.getTime());
                                        df.format(date);//定位时间
                                        mAmapLocation.getAddress();//地址，如果option中设置isNeedAddress为false，则没有此结果，网络定位结果中会有地址信息，GPS定位不返回地址信息。
                                        mAmapLocation.getCountry();//国家信息
                                        mAmapLocation.getProvince();//省信息
                                        mAmapLocation.getCity();//城市信息
                                        mAmapLocation.getDistrict();//城区信息
                                        mAmapLocation.getStreet();//街道信息
                                        mAmapLocation.getStreetNum();//街道门牌号信息
                                        mAmapLocation.getCityCode();//城市编码
                                        mAmapLocation.getAdCode();//地区编码
                                        mAmapLocation.getAoiName();//获取当前定位点的AOI信息

                                        mlocationClient.stopLocation();
                                    } else {
                                        //显示错误信息ErrCode是错误码，errInfo是错误信息，详见错误码表。
                                        Log.e("AmapError", "location Error, ErrCode:"
                                                + mAmapLocation.getErrorCode() + ", errInfo:"
                                                + mAmapLocation.getErrorInfo());
                                        int errorCode = mAmapLocation.getErrorCode();
                                        if (errorCode == 7 || errorCode == 12) {
                                            // 7=KEY错误/鉴权失败真机SHA1未在高德后台登记 12=缺少定位权限
                                            toast("定位服务未配置：请在高德后台登记当前签名的 SHA1");
                                        } else if (errorCode == 14 || errorCode == 4) {
                                            // 14=定位服务未开启 4=网络异常
                                            toast("定位失败，请打开手机「位置信息」后重试");
                                        } else {
                                            toast("定位失败(" + errorCode + ")，请稍后重试");
                                        }
                                    }
                                }
                            }
                        });
                        //设置定位模式为高精度模式，Battery_Saving为低功耗模式，Device_Sensors是仅设备模式
                        mLocationOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
                        //设置定位间隔,单位毫秒,默认为2000ms
                        mLocationOption.setInterval(2000);
                        mLocationOption.setOnceLocation(true);
                        mLocationOption.setOnceLocationLatest(true);

                        //设置定位参数
                        mlocationClient.setLocationOption(mLocationOption);
                        // 此方法为每隔固定时间会发起一次定位请求，为了减少电量消耗或网络流量消耗，
                        // 注意设置合适的定位时间的间隔（最小间隔支持为1000ms），并且在合适时间调用stopLocation()方法来取消定位请求
                        // 在定位结束后，在合适的生命周期调用onDestroy()方法
                        // 在单次定位情况下，定位无论成功与否，都无需调用stopLocation()方法移除请求，定位sdk内部会移除
                        //启动定位
                        mlocationClient.startLocation();
                    }
                }

                @Override
                public void deactivate() {
                    mListener = null;
                    if (mlocationClient != null) {
                        mlocationClient.stopLocation();
                        mlocationClient.onDestroy();
                    }
                    mlocationClient = null;
                }

            });// 设置定位监听
            aMap.getUiSettings().setMyLocationButtonEnabled(false);// 设置默认定位按钮是否显示
            //开启放缩手势
            aMap.getUiSettings().setZoomGesturesEnabled(true);
            //开启滑动手势
            aMap.getUiSettings().setScrollGesturesEnabled(true);
            //开启全部手势
            aMap.getUiSettings().setAllGesturesEnabled(true);
            aMap.setMyLocationEnabled(false);// 设置为true表示显示定位层并可触发定位，false表示隐藏定位层并不可触发定位，默认是false
            // 设置定位的类型为定位模式 ，可以由定位、跟随或地图根据面向方向旋转几种
            aMap.setMyLocationType(AMap.MAP_TYPE_NORMAL);
        }


        // 定位尚未回调时也会走到这里；先按默认半径做一次检索，避免进页面列表全空
        if (aMap != null) {
            doSearch(aMap.getCameraPosition().target);
        }

        MyLocationStyle myLocationStyle;
        myLocationStyle = new MyLocationStyle();//初始化定位蓝点样式类myLocationStyle.myLocationType(MyLocationStyle.LOCATION_TYPE_LOCATION_ROTATE);//连续定位、且将视角移动到地图中心点，定位点依照设备方向旋转，并且会跟随设备移动。（1秒1次定位）如果不设置myLocationType，默认也会执行此种模式。
        myLocationStyle.myLocationType(MyLocationStyle.LOCATION_TYPE_SHOW);
        myLocationStyle.interval(2000); //设置连续定位模式下的定位间隔，只在连续定位模式下生效，单次定位模式下不会生效。单位为毫秒。
        aMap.setMyLocationStyle(myLocationStyle);//设置定位蓝点的Style
        //aMap.getUiSettings().setMyLocationButtonEnabled(true);设置默认定位按钮是否显示，非必需设置。
        aMap.setMyLocationEnabled(true);// 设置为true表示启动显示定位蓝点，false表示隐藏定位蓝点并不进行定位，默认是false。

    }

    @Override
    protected void onEvent() {
        mBinding.tvAttention.setOnClickListener(v -> {

            PoiItem poiItem = null;
            for (int i = 0; i < mNearbyAdapter.getData().size(); i++) {
                if (mNearbyAdapter.getData().get(i).isIndoorMap()) {
                    poiItem = mNearbyAdapter.getData().get(i);
                }
            }

            if (poiItem == null) {
                toast("请选择位置");
                return;
            }

            Intent intent1 = new Intent();
            intent1.putExtra("city", poiItem.getCityName() + "·" + poiItem.getTitle());
            intent1.putExtra("lat", poiItem.getLatLonPoint().getLatitude() + "");
            intent1.putExtra("lon", poiItem.getLatLonPoint().getLongitude() + "");
            //               第一个参数，结果码，
            setResult(502, intent1);
            finish();
        });


        mBinding.tvSure.setOnClickListener(v -> {
            hideSoftInput(mBinding.tvSure);
            if (!StringUtils.isEmpty(mBinding.editSearch.getText().toString().trim())) {
                doKeyWordSearch();
            } else {
                toast("请输入小区/街道/写字楼等");
            }
        });
    }

    /**
     * 隐藏软键盘
     */
    protected void hideSoftInput(View view) {
        InputMethodManager mInputMethodManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        mInputMethodManager
                .hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /**
     * 周边检索
     */
    private void doSearch(LatLng ll) {
        // 定位还没成功（系统定位关闭/回调失败）时 mAmapLocation 为空，
        // 原来这里会直接 NPE，周边检索静默失败，列表一片空白。
        String cityName = "";
        String cityCode = "";
        if (mAmapLocation != null) {
            cityName = mAmapLocation.getCity() == null ? "" : mAmapLocation.getCity();
            cityCode = mAmapLocation.getCityCode() == null ? "" : mAmapLocation.getCityCode();
        }
        Log.e("ywh", "AmapLocation.getCity()---" + cityName + "   " + cityCode);
        // 城市名不能作为关键字，周边检索关键字留空，仅用边界过滤
        mQuery = new PoiSearch.Query("", "", cityCode);
        //keyWord表示搜索字符串，
        //第二个参数表示POI搜索类型，二者选填其一，选用POI搜索类型时建议填写类型代码，码表可以参考下方（而非文字）
        //cityCode表示POI搜索区域，可以是城市编码也可以是城市名称，也可以传空字符串，空字符串代表全国在全国范围内进行搜索
        mQuery.setPageSize(10);// 设置每页最多返回多少条poiitem
        mQuery.setPageNum(1);//设置查询页码

        try {
            mPoiSearch = new PoiSearch(SelectLocationActivity.this, mQuery);
            mPoiSearch.setOnPoiSearchListener(new PoiSearch.OnPoiSearchListener() {
                @Override
                public void onPoiSearched(PoiResult result, int rCode) {
                    initPoiSearched(result, rCode, 2);
                }

                @Override
                public void onPoiItemSearched(PoiItem poiItem, int i) {

                }
            });
            if (ll != null) {
                //周边检索POI
                mPoiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(ll.latitude,
                        ll.longitude), 1000));//设置周边搜索的中心点以及半径
            }
            mPoiSearch.searchPOIAsyn();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void initPoiSearched(PoiResult result, int rCode, int type) {
        if (rCode == AMapException.CODE_AMAP_SUCCESS) {
            if (result != null && result.getQuery() != null) {// 搜索poi的结果
                if (result.getQuery().equals(mQuery)) {// 是否是同一条

                    List<PoiItem> poiItems = result.getPois();// 取得第一页的poiitem数据，页数从数字0开始
                    List<SuggestionCity> suggestionCities = result
                            .getSearchSuggestionCitys();// 当搜索不到poiitem数据时，会返回含有搜索关键字的城市信息
                    if (poiItems != null && poiItems.size() > 0) {

                        for (int i = 0; i < poiItems.size(); i++) {
                            PoiItem poi = poiItems.get(i);
                            poi.setIndoorMap(false);
                        }

                        poiItems.get(0).setIndoorMap(true);

                        mNearbyAdapter.setNewInstance(poiItems);
                        mBinding.rlvAddress.smoothScrollToPosition(0);


                        if (type == 1) {
                            LatLng latLng = new LatLng(poiItems.get(0).getLatLonPoint().getLatitude(), poiItems.get(0).getLatLonPoint().getLongitude());
                            //改变可视区域为指定位置
                            //CameraPosition4个参数分别为位置，缩放级别，目标可视区域倾斜度，可视区域指向方向(正北逆时针算起，0-360)
                            CameraUpdate cameraUpdate = CameraUpdateFactory.newCameraPosition(new CameraPosition(latLng, 18, 0, 30));
                            aMap.moveCamera(cameraUpdate);//地图移向指定区域
                        }
                    } else if (suggestionCities != null
                            && suggestionCities.size() > 0) {
                        showSuggestCity(suggestionCities);
                    } else {
                        Log.e("ywh","对不起，没有搜索到相关数据！");
                    }
                }
            } else {
                Log.e("ywh","对不起，没有搜索到相关数据！");
            }
        } else {
            Log.e("ywh","" + rCode);
        }
    }

    /**
     * poi没有搜索到数据，返回一些发现城市的信息
     */
    private void showSuggestCity(List<SuggestionCity> cities) {
        String infomation = "热门城市\n";
        for (int i = 0; i < cities.size(); i++) {
            infomation += "城市名称:" + cities.get(i).getCityName() + "城市区号:"
                    + cities.get(i).getCityCode() + "城市编码:"
                    + cities.get(i).getAdCode() + "\n";
        }
        toast(infomation);
    }

    /**
     * 关键字检索
     */
    private void doKeyWordSearch() {
        //        KeyboardUtils.close(this);
        String keyword = mBinding.editSearch.getText().toString().trim();
        String cityCode = (mAmapLocation != null && mAmapLocation.getCityCode() != null)
                ? mAmapLocation.getCityCode() : "";
        mQuery = new PoiSearch.Query(keyword, "", cityCode);
        mQuery.setPageSize(10);// 设置每页最多返回多少条poiitem
        mQuery.setPageNum(1);//设置查询页码

        try {
            mPoiSearch = new PoiSearch(SelectLocationActivity.this, mQuery);
            mPoiSearch.setOnPoiSearchListener(new PoiSearch.OnPoiSearchListener() {
                @Override
                public void onPoiSearched(PoiResult poiResult, int i) {
                    initPoiSearched(poiResult, i, 1);
                }

                @Override
                public void onPoiItemSearched(PoiItem poiItem, int i) {

                }
            });
            mPoiSearch.searchPOIAsyn();
        } catch (Exception e) {
            e.printStackTrace();
            toast("搜索失败，请检查网络后重试");
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //在activity执行onDestroy时执行mBinding.mapView.onDestroy()，销毁地图
        if (mBinding.mapView != null)
            mBinding.mapView.onDestroy();
    }

    @Override
    protected void onResume() {
        super.onResume();
        //在activity执行onResume时执行mBinding.mapView.onResume ()，重新绘制加载地图
        if (mBinding.mapView != null)
            mBinding.mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        //在activity执行onPause时执行mBinding.mapView.onPause ()，暂停地图的绘制
        if (mBinding.mapView != null)
            mBinding.mapView.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        //在activity执行onSaveInstanceState时执行mBinding.mapView.onSaveInstanceState (outState)，保存地图当前的状态
        if (mBinding.mapView != null)
            mBinding.mapView.onSaveInstanceState(outState);
    }
}