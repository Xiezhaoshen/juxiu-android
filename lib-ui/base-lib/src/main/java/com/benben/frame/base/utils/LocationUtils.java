package com.benben.frame.base.utils;

import android.util.Log;

import androidx.annotation.NonNull;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.benben.utils.PermissionToolUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SPUtils;

import java.util.List;

public class LocationUtils {

    public static LocationUtils mInstance;



    private double latitude;  //获取纬度
    private double longitude; //获取经度


    //声明AMapLocationClientOption对象
    public AMapLocationClientOption mLocationOption = null;


    //声明AMapLocationClient类对象
    public AMapLocationClient mLocationClient = null;
    //声明定位回调监听器
    public AMapLocationListener mLocationListener = new AMapLocationListener() {
        @Override
        public void onLocationChanged(AMapLocation aMapLocation) {
            Log.e("ywh","onLocationChanged--------------------");
            if (aMapLocation != null) {
                if (aMapLocation.getErrorCode() == 0) {
                    //可在其中解析amapLocation获取相应内容。


                    latitude = aMapLocation.getLatitude();//获取纬度
                    longitude =  aMapLocation.getLongitude();//获取经度
                    String city = aMapLocation.getCity();

                    SPUtils.getInstance().put("latitude",latitude+"");
                    SPUtils.getInstance().put("longitude",longitude+"");
                    SPUtils.getInstance().put("city",city+"");

                    if (onLocationListener != null){
                        onLocationListener.onLocationChanged(aMapLocation);
                    }

                }else {
                    //定位失败时，可通过ErrCode（错误码）信息来确定失败的原因，errInfo是错误信息，详见错误码表。
                    Log.e("AmapError","location Error, ErrCode:"
                            + aMapLocation.getErrorCode() + ", errInfo:"
                            + aMapLocation.getErrorInfo());
                    if (onLocationListener != null){
                        onLocationListener.onDenied();
                    }
                }
            }
        }
    };


    public static LocationUtils getInstance() {
        if (mInstance == null) {
            synchronized (LocationUtils.class) {
                if (mInstance == null) {
                    mInstance = new LocationUtils();
                }
            }
        }
        return mInstance;
    }


    private void initLocation() {
        //初始化定位
        try {

            AMapLocationClient.updatePrivacyShow(ActivityUtils.getTopActivity(), true, true);
            AMapLocationClient.updatePrivacyAgree(ActivityUtils.getTopActivity(), true);

            mLocationClient = new AMapLocationClient(ActivityUtils.getTopActivity().getApplicationContext());
            //设置定位回调监听
            mLocationClient.setLocationListener(mLocationListener);

            //初始化AMapLocationClientOption对象
            mLocationOption = new AMapLocationClientOption();


            //设置定位模式为AMapLocationMode.Hight_Accuracy，高精度模式。
            mLocationOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);

            //设置定位模式为AMapLocationMode.Battery_Saving，低功耗模式。
//        mLocationOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Battery_Saving);


            //获取一次定位结果：//该方法默认为false。
            mLocationOption.setOnceLocation(true);

            //获取最近3s内精度最高的一次定位结果：
            //设置setOnceLocationLatest(boolean b)接口为true，启动定位时SDK会返回最近3s内精度最高的一次定位结果。如果设置其为true，setOnceLocation(boolean b)接口也会被设置为true，反之不会，默认为false。
            mLocationOption.setOnceLocationLatest(true);

//设置是否返回地址信息（默认返回地址信息）
            mLocationOption.setNeedAddress(true);

            //给定位客户端对象设置定位参数
            mLocationClient.setLocationOption(mLocationOption);
//启动定位
            mLocationClient.startLocation();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }



    }




    public void getLocation(OnLocationListener onLocationListener,boolean isHome){

        this.onLocationListener = onLocationListener;

        PermissionToolUtils.getInstance().requestLocation(ActivityUtils.getTopActivity(), new PermissionToolUtils.OnPermissionListener() {
            @Override
            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                initLocation();
            }

            @Override
            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                onLocationListener.onDenied();
            }
        },isHome);


    }


    private OnLocationListener onLocationListener;
    public void setOnLocationListener(OnLocationListener onLocationListener){
        this.onLocationListener = onLocationListener;
    }

    public interface OnLocationListener{
        void onLocationChanged(AMapLocation aMapLocation);

        default void onDenied(){};
    }

}
