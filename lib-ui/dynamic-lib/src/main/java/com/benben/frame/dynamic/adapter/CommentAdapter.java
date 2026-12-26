package com.benben.frame.dynamic.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.dynamic.R;
import com.benben.frame.dynamic.bean.DynamicCommentBean;
import com.benben.frame.dynamic.util.DynamicTimeUtils;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

public class CommentAdapter extends CommonQuickAdapter<DynamicCommentBean.Records > {

    private String  dynamicId = "";
    public CommentAdapter(String dynamicId) {
        super(R.layout.item_comment);
        this.dynamicId = dynamicId;
        addChildClickViewIds(R.id.riv_header);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, DynamicCommentBean.Records records) {
        ImageLoaderUtils.display(getContext(),baseViewHolder.getView(R.id.riv_header),records.getAvatar());
        baseViewHolder.setText(R.id.tv_name,records.getNickName());
        baseViewHolder.setText(R.id.tv_time,
                DynamicTimeUtils.format(records.getCreateTime(), records.getCreateTimeStr()));
        baseViewHolder.setText(R.id.tv_content,records.getContent());
        ImageView ivOpen = baseViewHolder.getView(R.id.iv_open);
        ImageView ivSex = baseViewHolder.getView(R.id.iv_sex);
        ivSex.setImageResource("2".equals(records.getSex())?R.mipmap.ic_sex_woman:R.mipmap.ic_sex_man);
        RecyclerView rvReply = baseViewHolder.getView(R.id.rv_reply);
        rvReply.setLayoutManager(new LinearLayoutManager(getContext()));
        SecondCommentAdapter secondCommentAdapter = new SecondCommentAdapter();
        rvReply.setAdapter(secondCommentAdapter);

        records.dataList = new ArrayList<>();
        int count = records.getNum();

        if (count >0){
            List<DynamicCommentBean.Records> list =  records.getReplys();
            records.dataList.addAll(list);
            //将二级的数据添加到二级评论list的集合里面
            secondCommentAdapter.setList(records.dataList);
            baseViewHolder.setVisible(R.id.ll_reply,true);
        }else{
            baseViewHolder.setVisible(R.id.ll_reply,false);
        }

        if (count >3){
            baseViewHolder.setVisible(R.id.ll_open,true);
            baseViewHolder.setText(R.id.tv_open_num, "展开" + (records.getNum() - 3) + "条评论");
            ivOpen.setImageResource(R.mipmap.img_comment_open);
        }else{
            baseViewHolder.setGone(R.id.ll_open,true);
        }
        secondCommentAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                sendCommentListener.onSend(baseViewHolder.getLayoutPosition(),position);
            }
        });

        secondCommentAdapter.setOnItemLongClickListener(new OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                sendCommentListener.onDelete(baseViewHolder.getLayoutPosition(),position);
                return false;
            }
        });

        baseViewHolder.getView(R.id.ll_open).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (records.isOpen()) {  //展开完了 要收起来
                    records.setOpen(false);
                    records.setPage(0);
                    List<DynamicCommentBean.Records> newList = records.dataList.subList(0, 3);//取前四条数据
                    records.dataList = newList;
                    secondCommentAdapter.setList(records.dataList);

                    baseViewHolder.setText(R.id.tv_open_num, "展开" + (records.getNum() - 3) + "条评论");
                    ivOpen.setImageResource(R.mipmap.img_comment_open);
                } else {
                    records.setPage(records.getPage() + 1);
                    ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_DYNAMIC_COMMENT_LIST_SECOND))
                            .addParam("commentId", records.getCommentId())
                            .addParam("postId",dynamicId)
                            .addParam("pageNo", records.getPage())
                            .addParam("pageSize", 10)
                            .build().getAsync(true, new ICallback<DynamicCommentBean>() {

                                @Override
                                public void onSuccess(DynamicCommentBean response) {
                                    if (records.getPage() == 1) {
                                        records.dataList.clear();
                                    }
                                    List<DynamicCommentBean.Records> rowsList = response.getRows();
                                    if (rowsList != null && rowsList.size() > 0) {
                                        records.dataList.addAll(rowsList);
                                        secondCommentAdapter.setList(records.dataList);
                                        if (records.dataList.size() >= records.getNum()) {
                                            baseViewHolder.setText(R.id.tv_open_num, "收起全部回复");
                                            ivOpen.setImageResource(R.mipmap.img_comment_close);
                                            records.setOpen(true);
                                        }
                                    }
                                }

                                @Override
                                public void onFail(String errorCode, String errorMsg) {

                                }

                            });
                }


            }
        });


    }



    private SendCommentListener sendCommentListener;
    public void setSendCommentListener(SendCommentListener sendCommentListener){
        this.sendCommentListener = sendCommentListener;
    }

    public interface SendCommentListener{
        void onSend(int position,int index);
        void onDelete(int position,int index);
    }
}
