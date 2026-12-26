package com.benben.frame.base.pop;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.bean.Province;
import com.benben.frame.base.bean.ProvinceDataBean;
import com.benben.frame.base.databinding.PopUserProvinceBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ChooseProvincePop extends BasePopup {

    private List<Integer> ageList = new ArrayList<>();

    private int startAge = 18;
    private int endAge = 18;

    private PopUserProvinceBinding mBinding;
    private List<String> provinceList = new ArrayList<>();
    private Context mContext;
    private String province;

    public ChooseProvincePop(Context context) {
        super(context);

        setPopupGravity(Gravity.BOTTOM);
        setContentView(com.benben.frame.base.R.layout.pop_user_province);
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);

        mBinding = DataBindingUtil.bind(getContentView());


        initData();

        mBinding.province.setData(provinceList);
        province = provinceList.get(0);

        mBinding.province.setOnWheelChangedListener(new OnWheelChangedListener() {
            @Override
            public void onWheelScrolled(WheelView view, int offset) {

            }

            @Override
            public void onWheelSelected(WheelView view, int position) {
                province = provinceList.get(position);
            }

            @Override
            public void onWheelScrollStateChanged(WheelView view, int state) {

            }

            @Override
            public void onWheelLoopFinished(WheelView view) {

            }
        });
        mBinding.tvCancel.setOnClickListener(v -> {
            dismiss();
        });

        mBinding.tvConfirm.setOnClickListener(v -> {
            if (TextUtils.isEmpty(province)) {
                showToast("请选择所在省份");
                return;
            }
            chooseProvinceListener.chooseProvince(province);
            dismiss();
        });
    }

    private void initData() {
        String JsonData = getJson(ActivityUtils.getTopActivity(), "area.json");//获取assets目录下的json文件数据
        Type arrayType = GsonUtils.getType(ProvinceDataBean.class);
        ProvinceDataBean mData = GsonUtils.fromJson(JsonData, arrayType);
        List<@NotNull Province> provinces = mData.getProvinces();

        for (int i = 0; i < provinces.size(); i++) {
            provinceList.add(provinces.get(i).getProvinceName());
        }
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

    public interface ChooseProvinceListener {
        void chooseProvince(String address);
    }

    private ChooseProvinceListener chooseProvinceListener;

    public void setChooseProvinceListener(ChooseProvinceListener chooseProvinceListener) {
        this.chooseProvinceListener = chooseProvinceListener;
    }
}
