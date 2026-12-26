package com.benben.room.xpop;

import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.lxj.xpopup.core.CenterPopupView;


public class AddTalentPopup extends CenterPopupView {
    String title;
    Context mcontext;
   public OnItemListener listener;
    public AddTalentPopup(@NonNull Context context, String title, OnItemListener listener) {
        super(context);
        mcontext=context;
        this.title=title;
        this.listener=listener;
    }




    @Override
    protected int getImplLayoutId() {
        return R.layout.dialog_add_talent;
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
