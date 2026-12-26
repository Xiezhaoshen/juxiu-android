package com.benben.dome.settings.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.manager.AccountManger;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.FeedbackRecordBean;
import com.benben.widget.pictureshow.CustomShowPicketerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.Collections;

/*
 * User：yuwt
 * Date：2020/12/28
 * Time：16:56
 * describe： 全部评价列表的适配器
 */
public class FeedbackRecordAdapter extends CommonQuickAdapter<FeedbackRecordBean> {
    private Context mContext;

    public FeedbackRecordAdapter(Context context) {
        super(R.layout.item_feedback_record);
        this.mContext = context;
    }

    @Override
    protected void convert(BaseViewHolder holder, final FeedbackRecordBean bean) {
        holder//.setText(R.id.tv_connet, bean.getBody())
                .setText(R.id.tv_phone, "联系方式：" + bean.getContactWay())
                .setGone(R.id.tv_phone, TextUtils.isEmpty(bean.getContactWay()))
                .setText(R.id.tv_type, "反馈类型：" + bean.getFeedbackType())
                .setGone(R.id.tv_type, (bean.getType() == null || bean.getType().isEmpty()))
                .setText(R.id.tv_time, "反馈时间：" + bean.getCreateTime())
                .setText(R.id.tv_reply_connet, String.valueOf(bean.getHandleContent()))
                .setGone(R.id.ll_reply, bean.getHandleFlag() != 1);

      TextView text = holder.getView(R.id.tv_connet);
        CustomShowPicketerView nineGridView = holder.getView(R.id.ngv_view);
        //先设置原始文本
        text.setText(bean.getContent());
        text.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                int lineCount = text.getLineCount();
                if (lineCount > 2) {

                    float lineWidth = text.getLayout().getLineWidth(0);
                    //获取第一行最后一个字符的下标
                    int lineEnd = text.getLayout().getLineEnd(0);
                    //计算每个字符占的宽度
                    float widthPerChar = lineWidth / (lineEnd + 1);
                    //计算TextView一行能够放下多少个字符
                    int numberPerLine = (int) Math.floor(text.getWidth() / widthPerChar);
                    //在原始字符串中插入一个空格，插入的位置为numberPerLine - 1
                    String body = bean.getContent();
                    String substring = body.substring(0, (numberPerLine - 2) * 2);
                    StringBuilder stringBuilder = new StringBuilder(substring);//.insert(numberPerLine - 1, " ");

                    //SpannableString的构建
                    SpannableString spannableString = new SpannableString(stringBuilder.toString() + "  ");
                    Drawable drawable = mContext.getResources().getDrawable(R.mipmap.icon_feed_back);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    ImageSpan imageSpan = new ImageSpan(drawable, ImageSpan.ALIGN_BASELINE);
                    spannableString.setSpan(imageSpan, spannableString.length() - 1, spannableString.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

                    spannableString.setSpan(new ClickableSpan() {
                        @Override
                        public void onClick(@NonNull View widget) {
                            Log.e("tag", "onClick: ");
                            int line = text.getLineCount();
                            text.setText(bean.getContent());

                        }
                    }, spannableString.length() - 1, spannableString.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                    text.setText(spannableString);
                    text.setMovementMethod(LinkMovementMethod.getInstance());

                }
                text.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

//使用post方法，在TextView完成绘制流程后在消息队列中被调用


        ImageView view = holder.getView(R.id.iv_head);
        if (AccountManger.getInstance().isLogin()) {
            ImageLoader.loadNetImage(mContext,AccountManger.getInstance().getUserInfo().userHeader(), R.mipmap.ic_logo, view);
        }
        String[] split = bean.getImgUrl().split(",");
        if (split!=null&&split.length>0) {

            ArrayList<String> thumb = getIMageList(split);
            if (thumb.isEmpty()) {
                nineGridView.setVisibility(View.GONE);
            } else {
                nineGridView.setData(thumb);
                nineGridView.setVisibility(View.VISIBLE);
            }
        } else {
            nineGridView.setVisibility(View.GONE);
        }


    }

    private ArrayList<String> getIMageList(String[] split) {

        ArrayList<String> thumb = new ArrayList(split.length) ;
        Collections.addAll(thumb,split);
        ArrayList<String> images = new ArrayList<>();
        for (int i = 0; i < thumb.size(); i++) {
            String path = thumb.get(i);
            images.add(path);
        }
        return images;
    }
}
