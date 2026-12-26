package com.benben.widget.xpop;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;


public class ViolationPopup extends CenterPopupView {
    String title;
    Context mcontext;
   public OnItemListener listener;
    public ViolationPopup(@NonNull Context context, String title, OnItemListener listener) {
        super(context);
        mcontext=context;
        this.title=title;
        this.listener=listener;
    }




    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_violation_pop;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        TextView tvTitle = (TextView) findViewById(R.id.tvTitle);

        tvTitle.setText(title);



    }

  public   interface OnItemListener {
        public void onItemSignin( String s);
    }


}
