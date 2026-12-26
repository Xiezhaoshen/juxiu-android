package com.benben.frame.wallet.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.benben.frame.wallet.R
import com.benben.frame.wallet.bean.InviteBannerBean
import com.benben.frame.wallet.databinding.ItemInviteFirendsBinding
import com.youth.banner.adapter.BannerAdapter

class InviteBannerAdapter : BannerAdapter<InviteBannerBean, InviteBannerAdapter.ViewHolder>(null) {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val binding = ItemInviteFirendsBinding.bind(view)
        val holder = InviteFriendViewHolder(binding)
    }

    override fun onCreateHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_invite_firends, parent, false)
        return ViewHolder(view)
    }

    override fun onBindView(holder: ViewHolder, data: InviteBannerBean, position: Int, size: Int) {
        holder.holder.onBind(holder.itemView.context, position, data)
    }
}
