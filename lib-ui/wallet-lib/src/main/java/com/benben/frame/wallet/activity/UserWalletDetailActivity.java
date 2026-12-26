package com.benben.frame.wallet.activity;

import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.recycle.BaseFragmentAdapter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivityWalletDetailBinding;
import com.benben.frame.wallet.dialog.CalendarScreenDialog;
import com.benben.frame.wallet.fragment.ClassWalletListFragment;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.ToolBarView;


/**
 * @Author : mi
 * @Time : On 2021/8/2 18:05
 * @Description : 余额明细
 */
@Route(path = RoutePathCommon.ACTIVITY_USER_WALLET_DETAIL)
public class UserWalletDetailActivity extends BaseMVPActivity< ActivityWalletDetailBinding> {


    private BaseFragmentAdapter mFragmentAdapter;
    private int mType = 0;//type 0全部，1收入记录，2支出记录
    private int mTypePage = 0;//type 0收益明细/1推广记录
    private int page = 1;
    private String start_data = "" ;//筛选开始时间
    private String end_data = "" ;//筛选结束时间

    private ClassWalletListFragment fragment;//全部
    private ClassWalletListFragment fragment2;//收入
    private ClassWalletListFragment fragment3;//支出



    /**
     * 初始化View
     */
    private void initView() {
        mFragmentAdapter = new BaseFragmentAdapter(getSupportFragmentManager());
        mBinding.vpContent.setAdapter(mFragmentAdapter);
        mBinding.vpContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                mType = position;
                getStartEnd();
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        fragment = ClassWalletListFragment.getInstance(0, mTypePage);
        fragment2 = ClassWalletListFragment.getInstance(1, mTypePage);
        fragment3 = ClassWalletListFragment.getInstance(2, mTypePage);

        mFragmentAdapter.add(fragment);
        mFragmentAdapter.add(fragment2);
        mFragmentAdapter.add(fragment3);

        mFragmentAdapter.notifyDataSetChanged();
        mBinding.vpContent.setOffscreenPageLimit(3);

        mBinding.tab.setViewPager(mBinding.vpContent,  getResources().getStringArray(R.array.wallet_detail_tab));


    }


    /**
     * 时间日历筛选刷新
     */
    private void getStartEnd(){
        if (mType==0){
            fragment.setStartEnd(mType,mTypePage,start_data,end_data);
        }else if (mType==1){
            fragment2.setStartEnd(mType,mTypePage,start_data,end_data);
        }else if (mType==2){
            fragment3.setStartEnd(mType,mTypePage,start_data,end_data);
        }
    }



    @Override
    protected int onLayoutId() {
        return R.layout.activity_wallet_detail;
    }

    @Override
    protected void onInitView() {
        this.mType = getIntent().getIntExtra("type", 0);
        this.mTypePage = getIntent().getIntExtra("mTypePage", 0);
        mBinding.bar.setOnRightClick(new ToolBarView.OnToolBarClick() {
            @Override
            public void rightClick() {
                showCalendar();
            }
        });


        initView();
    }

    private void showCalendar() {
        CalendarScreenDialog dialog = new CalendarScreenDialog(this);
        dialog.setOnCalendarListener(new CalendarScreenDialog.setOnCalendarListener() {
            @Override
            public void OnCalendarListener(String left_date, String right_date) {
                start_data = left_date;
                end_data = right_date;
                getStartEnd();
            }
        });
        dialog.show();
    }

    @Override
    protected void onEvent() {

    }

}
