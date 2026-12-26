package com.benben.frame.base.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopInteractionMessageBinding;

public class InteractionMessagePop extends BasePopup{

    private PopInteractionMessageBinding mBinding;
    public InteractionMessagePop(Context context) {
        super(context);

        setPopupGravity(Gravity.TOP|Gravity.CENTER);
        setContentView(R.layout.pop_interaction_message);
    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());


        mBinding.tvAll.setOnClickListener(v -> {
            if (interactionMessageListener != null){
                interactionMessageListener.onAll();
            }
            dismiss();
        });

        mBinding.tvThumb.setOnClickListener(v -> {
            if (interactionMessageListener != null){
                interactionMessageListener.onThumb();
            }
            dismiss();
        });

        mBinding.tvComment.setOnClickListener(v -> {
            if (interactionMessageListener != null){
                interactionMessageListener.onComment();
            }
            dismiss();
        });

    }



    private InteractionMessageListener interactionMessageListener;
    public void setInteractionMessageListener(InteractionMessageListener interactionMessageListener){
        this.interactionMessageListener = interactionMessageListener;
    }
    public interface InteractionMessageListener{
        void onAll();
        void onThumb();
        void onComment();
    }


}
