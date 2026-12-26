package com.benben.frame.base;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.benben.basecommon.imageload.ImageLoader;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/22
 * Time: 16:49
 * 项目名称：基础框架
 * 类名称：LevelView
 */
public class LevelView extends LinearLayout {
    ImageView bg;
    TextView level;
    public void setTextSize(float size){
        level.setTextSize(TypedValue.COMPLEX_UNIT_SP,size);
    }
    public void setLevelInfo(String levelLogo, String level) {
       if(!TextUtils.isEmpty(levelLogo))
           ImageLoader.loadNetImage(getContext(),levelLogo,R.mipmap.ic_vip_no,bg);
       else bg.setImageResource(R.mipmap.ic_vip_no);
        this.level.setText("VIP "+level);
    }

    public LevelView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public LevelView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public LevelView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.level_view, this, true);
        bg = inflate.findViewById(R.id.c_level_bg);
        level = inflate.findViewById(R.id.c_level);
    }
}
