package com.benben.adapter;

import android.view.View;
import android.view.ViewGroup;

/**
  *
  * @ClassName:      BaseAutoAdapter
  * @Description:     首页小模块
  * @Author:         作者名
  * @CreateDate:     2019/12/19 0019 18:53
  * @UpdateUser:     更新者：
  * @UpdateDate:     2019/12/19 0019 18:53
  * @UpdateRemark:   更新说明：
  * @Version:        1.0
 */
public abstract class BaseAutoAdapter {


    public abstract int getCounts(); //返回数据数量

    public abstract Object getItem(int position); //当前Item的数据

    public abstract View getItemView(int position, ViewGroup parent); //返回Item的布局


}
