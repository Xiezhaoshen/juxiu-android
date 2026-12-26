package com.benben.frame.base.app;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.base.R;
import com.benben.frame.base.bean.CommonConfig;
import com.benben.frame.base.databinding.ActivityListBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/4/12
 * Time: 14:33
 * 项目名称：基础框架
 * 类名称：BaseListActivity
 */

/**
 *
 * @param <T>接口返回Bean
 */
public abstract class BaseListActivity<T> extends BaseMVPActivity<ActivityListBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_list;
    }
    public abstract String titleName();

    /**
     * 列表的adapter
     * @return
     */
    public abstract CommonQuickAdapter getAdapter();

    /**
     * 请求的参数
     * @param params
     * @return
     */
    public  abstract Map<String, Object> requestParams(Map<String, Object> params);
    public abstract  void  addData(int page,Map<String, Object> params);

    @Override
    protected void onInitView() {
        mBinding.bar.setTitleText(titleName());
        initAdapter();
    }

    private void initAdapter() {
        mBinding.crv.setAdapter(getAdapter());
        mBinding.crv.setRefreshListener(new BaseCustomRecyclerView.RefreshListener() {
            @Override
            public void refresh(int page) {
                getData(page);
            }

            @Override
            public void load(int page) {
                getData(page);
            }
        });

    }



    private void getData(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum",page);
        params.put("pageSize", CommonConfig.PAGE_SIZE);
        requestParams(params);
        addData(page,params);
    }

    /**
     * 刷新列表数据
     */

    public void refreshList(){
        mBinding.crv.iniRefresh(1);
        getData(1);
    }
    @Override
    protected void onEvent() {

    }
}
