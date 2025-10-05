package com.batuhanozdemir.twicetagram.adapter

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.DialogInterface.OnClickListener
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.batuhanozdemir.twicetagram.databinding.ProfileRowBinding
import com.batuhanozdemir.twicetagram.model.Post
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.squareup.picasso.Picasso

class ProfileAdapter(val myPosts: ArrayList<Post>) : RecyclerView.Adapter<ProfileAdapter.ProfileHolder>() {

    private val db = Firebase.firestore

    class ProfileHolder(val binding: ProfileRowBinding) : ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileHolder {
        val binding = ProfileRowBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ProfileHolder(binding)
    }

    override fun getItemCount(): Int {
        return myPosts.size
    }

    override fun onBindViewHolder(holder: ProfileHolder, position: Int) {
        holder.binding.recyclerCommentText.text = myPosts[position].comment
        Picasso.get().load(myPosts[position].downloadUrl).into(holder.binding.recyclerImageView)
        holder.binding.deletebtn.setOnClickListener {
            val alert = AlertDialog.Builder(it.context)
            alert.setTitle("Post Silinecek")
                .setMessage("Silmek istediğinize emin misiniz?")
                .setPositiveButton("Evet", object: OnClickListener{
                    override fun onClick(p0: DialogInterface?, p1: Int) {
                        try {
                            db.collection("Posts").document(myPosts[position].id).delete()
                        }catch (e: Exception){
                            e.printStackTrace()
                        }
                    }
                })
                .setNegativeButton("Hayır", object : OnClickListener {
                    override fun onClick(p0: DialogInterface?, p1: Int) {
                        //
                    }
                })
                .show()



        }
    }

}