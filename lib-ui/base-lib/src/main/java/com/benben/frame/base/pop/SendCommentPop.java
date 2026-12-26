package com.benben.frame.base.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.frame.base.R;
import com.benben.frame.base.adapter.EmojiAdapter;
import com.benben.frame.base.databinding.PopSendCommentBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.lxj.xpopup.core.BottomPopupView;

import java.util.ArrayList;
import java.util.List;

/**
 * 发布评论
 */
public class SendCommentPop extends BottomPopupView implements View.OnClickListener {

    private String name;
    private Context mContext;

    String[] emojis = {
            "😊", "😨", "😍", "😳", "😎", "😭", "😌", "😵", "😴", "😢", "😅", "😡", "😜", "😀", "😲", "😟", "😤", "😞", "😫", "😣", "😈", "😉", "😯",
            "😕", "😰", "😋", "😝", "😓", "😀", "😂", "😘", "😒", "😏", "😶", "😱", "😖", "😩", "😔", "😑", "😚", "😪", "😇", "🙊", "👊", "👎", "☝️",
            "✌️", "😬", "😷", "🙈", "👌", "👋", "✊", "💪", "😆", "☺️", "🙉", "👍", "🙏", "✋", "☀️", "☕️", "⛄️", "📚", "🎁", "🎉", "🍦", "☁️", "❄️",
            "⚡️", "💰", "🎂", "🎓", "🍖", "☔️", "⛅️", "✏️", "💩", "🎄", "🍷", "🎤", "🏀", "🀄️", "💣", "📢", "🌍", "🍫", "🎲", "🏂", "💡", "💤", "🚫",
            "🌻", "🍻", "🎵", "🏡", "💢", "📞", "🚿", "🍚", "👪", "👼", "💊", "🔫", "🌹", "🐶", "💄", "👫", "👽", "💋", "🌙", "🍉", "🐷", "💔", "👻",
            "😈", "💍", "🌲", "🐴", "👑", "🔥", "⭐️", "⚽️", "🕖", "⏰", "😁", "🚀", "⏳"};

    List<String> emoList = new ArrayList<>();

    PopSendCommentBinding mBinding;

    public SendCommentPop(Context context) {
        super(context);
        this.mContext = context;
    }

    public SendCommentPop(Context context, String name) {
        super(context);
        this.mContext = context;
        this.name = name;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_send_comment;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = DataBindingUtil.bind(getPopupImplView());
        initEmojiData();
        mBinding.tvSend.setOnClickListener(this);
        mBinding.ivFace.setOnClickListener(this);
        if (ObjectUtils.isNotEmpty(name)) {
            sentCommentName(name);
        }
    }

    public void sentCommentName(String name) {
        mBinding.etContent.setHint("回复：" + name);
    }


    private void initEmojiData() {
        for (int i = 0; i < emojis.length; i++) {
            emoList.add(emojis[i]);
        }


        mBinding.rvEmoji.setLayoutManager(new GridLayoutManager(getContext(), 8));
        EmojiAdapter emojiAdapter = new EmojiAdapter();
        mBinding.rvEmoji.setAdapter(emojiAdapter);
        emojiAdapter.setList(emoList);

        emojiAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                String emoji = emojiAdapter.getData().get(position);
                String content = mBinding.etContent.getText().toString();
                String emjContent = content + emoji;
                mBinding.etContent.setText(emjContent);
                mBinding.etContent.setSelection(emjContent.length());
            }
        });
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.tv_send) {
            String content = mBinding.etContent.getText().toString();
            if (TextUtils.isEmpty(content)) {
                ToastUtils.showShort("请输入评论的内容");
                return;
            }
            if (onSendListener != null) {
                onSendListener.onSend(content);
            }
        } else if (view.getId() == R.id.iv_face) {
            if (mBinding.rvEmoji.getVisibility() == View.VISIBLE) {
                mBinding.rvEmoji.setVisibility(View.GONE);
            } else {
                InputMethodManager imm = (InputMethodManager) ActivityUtils.getTopActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(mBinding.rvEmoji.getWindowToken(), 0);
                mBinding.rvEmoji.setVisibility(View.VISIBLE);
            }
        }
    }

    public interface OnSendListener {
        void onSend(String content);
    }

    private OnSendListener onSendListener;

    public void setOnSendListener(OnSendListener onSendListener) {
        this.onSendListener = onSendListener;
    }
}