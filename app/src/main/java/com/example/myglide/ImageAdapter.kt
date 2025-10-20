package com.example.myglide

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ImageAdapter(private val uriList: List<String>) : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>(){


    inner class ImageViewHolder(itemView: View, val id: Int) : RecyclerView.ViewHolder(itemView) {
        private val imageView = itemView.findViewById<LoggingImageView>(R.id.imageView)
        private val idLabel = itemView.findViewById<TextView>(R.id.idLabel)

        fun bind(position: Int) {
            idLabel.text = "ViewHolder $id, Position $position"
//            MyGlide.with(imageView.context).load(uriList[position]).into(imageView)
        }
    }


    companion object {
        private const val TAG = "ImageAdapterLifecycle"
    }

    private var nextViewHolderId = 0


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.image_item, parent, false)

        val id = nextViewHolderId++
        Log.d(TAG, "ImageAdapter onCreateViewHolder id $id")
        return ImageViewHolder(view, id)
    }

    override fun getItemCount(): Int {
        return uriList.size
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        holder.bind(position)
        Log.d(TAG, "ImageAdapter onBindViewHolder id ${holder.id} to position $position")
    }

    override fun onViewRecycled(holder: ImageViewHolder) {
        super.onViewRecycled(holder)
        Log.d(TAG, "ImageAdapter onViewRecycled id ${holder.id}")
    }
}