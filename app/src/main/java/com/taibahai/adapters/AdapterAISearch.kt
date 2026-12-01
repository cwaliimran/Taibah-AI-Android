package com.taibahai.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.network.interfaces.OnItemClick
import com.taibahai.R
import com.taibahai.models.ModelSearchAI
import com.taibahai.utils.toFormattedHtml

class AdapterAISearch( val context: Context, val messageList: ArrayList<ModelSearchAI>, var listener:OnItemClick) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    val ItemSend = 1
    val ItemReceive = 2


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        if (viewType == ItemSend) {
            val view: View = LayoutInflater.from(context).inflate(R.layout.item_send_message, parent, false)
            return SentMessageViewHolder(view)
        } else {
            val view: View = LayoutInflater.from(context).inflate(R.layout.item_receive_message, parent, false)
            return ReceiveMessageViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val currentMessage = messageList[position]
        if (holder.itemViewType == ItemSend) {
            val viewHolder = holder as SentMessageViewHolder
            viewHolder.sendMessage.text = currentMessage.message
        } else {
            val viewHolder = holder as ReceiveMessageViewHolder
            viewHolder.receiveMessage.text = currentMessage.message.toFormattedHtml()

            holder.ivPlay.setOnClickListener {

                listener.onClick(position,  "play")
            }

            holder.ivPause.setOnClickListener {
                listener.onClick(position,  "pause")
            }

        }
    }




    override fun getItemViewType(position: Int): Int {
        val currentMessage = messageList[position]
        return if (currentMessage.isUser) {
            ItemSend
        } else {
            ItemReceive
        }
    }




    override fun getItemCount(): Int {
        return messageList.size
    }

    class SentMessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val sendMessage = itemView.findViewById<TextView>(R.id.tvSendMessage)
    }

    class ReceiveMessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val receiveMessage = itemView.findViewById<TextView>(R.id.tvResponse)
        val ivPlay=itemView.findViewById<ImageView>(R.id.play)
        val ivPause=itemView.findViewById<ImageView>(R.id.ivPause)

    }
}