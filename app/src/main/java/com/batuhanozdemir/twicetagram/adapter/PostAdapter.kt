package com.batuhanozdemir.twicetagram.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.batuhanozdemir.twicetagram.databinding.ProfileRowBinding
import com.batuhanozdemir.twicetagram.databinding.RecyclerRowBinding
import com.batuhanozdemir.twicetagram.model.Post
import com.squareup.picasso.Picasso

class PostAdapter (val postList: ArrayList<Post>) : RecyclerView.Adapter<PostAdapter.PostHolder>(){

    class PostHolder(val binding: RecyclerRowBinding) : ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostHolder {
        val binding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostHolder(binding)
    }

    override fun getItemCount(): Int {
        return postList.size
    }

    override fun onBindViewHolder(holder: PostHolder, position: Int) {
        holder.binding.recyclerEmailText.text = postList[position].email
        holder.binding.recyclerCommentText.text = postList[position].comment
        Picasso.get().load(postList[position].downloadUrl).into(holder.binding.recyclerImageView)
    }

}