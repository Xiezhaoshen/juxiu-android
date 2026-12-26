package com.benben.frame.wallet.activity;

import android.text.Html;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.VIPCenterBean;
import com.benben.frame.wallet.databinding.ActivityVipCenterBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.basecommon.BenBenTools;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/3
 * Time: 14:22
 * 项目名称：基础框架
 * 类名称：VIPCenterActivity
 */
@Route(path = RoutePathCommon.ACTIVITY_CENTER_VIP)
public class VIPCenterActivity extends BaseMVPActivity< ActivityVipCenterBinding>  {
    private VIPCenterBean vipBean;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_vip_center;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("会员中心");
        setCenterTextColor(R.color.white);
        setLefBack(R.mipmap.ic_back_white);


    }

    @Override
    protected void onEvent() {
        click(mBinding.tvAdd,o -> {
            if(vipBean==null)
                return;

        });
        click(mBinding.buy,o -> {
            if(vipBean==null)
                return;
            OrderPayActivity.toIntent(this,vipBean.getPrice(),"","");
        });
    }


    public void setData(VIPCenterBean response) {
        vipBean = response;
        ImageLoader.loadNetImage(this,response.getAvatar(),R.mipmap.ic_defalt_header,mBinding.rivHeader);
        ImageLoader.loadNetImage(this,response.getUrl(),mBinding.ivStartLevel);
        ImageLoader.loadNetImage(this,response.getNextUrl(),mBinding.ivEndLevel);
        if(response.getIsVip()==1) {
            mBinding.tvNoVip.setVisibility(View.GONE);
            mBinding.ivStartLevel.setVisibility(View.VISIBLE);
            mBinding.tvStartLevel.setVisibility(View.VISIBLE);
            mBinding.vip.setVisibility(View.VISIBLE);
            mBinding.vip.setLevelInfo(response.getUrl(),vipBean.getLevel()+"");
            mBinding.tvStartLevel.setText("LV "+vipBean.getLevel());
            mBinding.tvEndLevel.setText("LV "+vipBean.getNextLevel());
            mBinding.tvTime.setText("到期时间："+response.getVipOveryTime());
            mBinding.tvAdd.setVisibility(View.VISIBLE);
            mBinding.tvAddCount.setText(response.getUseBagNum()+"/"+response.getBagNum());
            if(BenBenTools.compare(response.getBagNum(),"0")==0){
                mBinding.llMyQuestion.setVisibility(View.GONE);
            }else {
                mBinding.llMyQuestion.setVisibility(View.VISIBLE);
            }
            mBinding.buy.setText("立即续费");
        }else {
            mBinding.tvNoVip.setVisibility(View.VISIBLE);
            mBinding.ivStartLevel.setVisibility(View.GONE);
            mBinding.tvStartLevel.setVisibility(View.GONE);
            mBinding.llMyQuestion.setVisibility(View.GONE);
            mBinding.vip.setVisibility(View.GONE);
            mBinding.tvAdd.setVisibility(View.GONE);
            mBinding.vip.setVisibility(View.GONE);
            mBinding.buy.setText("立即开通");
        }


        mBinding.price.setText("¥"+ BenBenTools.num2(response.getPrice())+"（"+response.getDays()+"天）");
        mBinding.tvMoney.setText(BenBenTools.num2Decimal(response.getPayMoney()).intValue()+"");
        mBinding.tvPost.setText(response.getThisMonthNum()+"/"+response.getTotalNum());
        mBinding.tvLevelValue.setText("距离成为会员还差"+BenBenTools.num2Decimal(response.getResidueMoney())+"元");
        mBinding.bar.setMax(response.getTotalMoney());
        mBinding.bar.setProgress(BenBenTools.num2Decimal(response.getPayMoney()).intValue());
        mBinding.rule.setText(Html.fromHtml(response.getVipConfig()));
        mBinding.tvName.setText(response.getNickname());
    }

    @Override
    protected boolean isUseEventBus() {
        return  true;
    }
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event){
        if(event.getType()==MessageEvent.PAY_SUCCESS){

        }
    }

}
