package com.benben.frame.user.pop;

import android.content.Context;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.R;
import com.benben.frame.base.databinding.PopSoundLabelsBinding;
import com.benben.frame.base.pop.BasePopup;
import com.benben.frame.login.bean.CharacterBean;
import com.benben.frame.user.adapter.SoundLabelsAdapter;
import com.benben.utils.FlowLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 声音标签
 */
public class SoundLabelsPop extends BasePopup {


    private Context mContext;
    private PopSoundLabelsBinding mBinding;
    private SoundLabelsAdapter soundLabelsAdapter;
    private List<CharacterBean> list = new ArrayList<>();
    private List<CharacterBean> selectList = new ArrayList<>();

    public SoundLabelsPop(Context context, List<CharacterBean> list) {
        super(context);
        this.mContext = context;
        this.list = list;
        setPopupGravity(Gravity.CENTER);
        setContentView(createPopupById(R.layout.pop_sound_labels));
    }


    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());


        mBinding.rvContent.setLayoutManager(new GridLayoutManager(getContext(),3));
        soundLabelsAdapter = new SoundLabelsAdapter();
        mBinding.rvContent.setAdapter(soundLabelsAdapter);
        soundLabelsAdapter.setList(list);


        soundLabelsAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                List<CharacterBean> list = soundLabelsAdapter.getData();

                if (list.get(position).isChecked()){
                    resetData(list.get(position).getValue());
                    selectList.remove(list.get(position));
                }else{
                    if (selectList.size() >=3){
                        ToastUtils.showShort("最多选择3个");
                        return;
                    }
                    soundLabelsAdapter.getData().get(position).setChecked(true);
                    list.get(position).setChecked(true);

                    selectList.add(soundLabelsAdapter.getData().get(position));
                }

                soundLabelsAdapter.notifyItemChanged(position);
            }
        });


        mBinding.tvConfirm.setOnClickListener(v -> {

            if (selectList.size() == 0){
                ToastUtils.showShort("请选择声音标签");
                return;
            }
            if (onSoundLabelsListener !=  null){
                onSoundLabelsListener.onSelect(selectList);
            }
        });

        mBinding.ivClose.setOnClickListener(v -> {
            dismiss();
        });
    }

    private void resetData(String value) {
        List<CharacterBean> list = soundLabelsAdapter.getData();
        for (int i = 0;i<list.size();i++){
            CharacterBean characterBean =   list.get(i);
            if (characterBean.getValue().equals(value)){
                soundLabelsAdapter.getData().get(i).setChecked(false);
                soundLabelsAdapter.notifyItemChanged(i);
                return;
            }
        }
    }


    private OnSoundLabelsListener onSoundLabelsListener;
    public void setOnSoundLabelsListener(OnSoundLabelsListener onSoundLabelsListener){
        this.onSoundLabelsListener = onSoundLabelsListener;
    }

    public interface OnSoundLabelsListener{
        void onSelect(List<CharacterBean> list);
    }

    

}
