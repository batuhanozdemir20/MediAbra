package com.batuhanozdemir.twicetagram.view

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.DialogInterface.OnClickListener
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.batuhanozdemir.twicetagram.R
import com.batuhanozdemir.twicetagram.adapter.PostAdapter
import com.batuhanozdemir.twicetagram.databinding.ActivityFeedBinding
import com.batuhanozdemir.twicetagram.model.Post
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.firebase.messaging.FirebaseMessaging

class FeedActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFeedBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    lateinit var posts: ArrayList<Post>
    private lateinit var postAdapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFeedBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setLogo(R.drawable.mediabratext)
        supportActionBar?.setDisplayUseLogoEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        FirebaseMessaging.getInstance().subscribeToTopic("allUsers")

        auth = Firebase.auth
        db = Firebase.firestore

        posts = ArrayList<Post>()

        getData()

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        postAdapter = PostAdapter(posts)
        binding.recyclerView.adapter = postAdapter
    }

    private fun getData(){
        db.collection("Posts").orderBy("date", Query.Direction.DESCENDING).addSnapshotListener { value, error ->
            if (error != null){
                Toast.makeText(this, error.localizedMessage, Toast.LENGTH_LONG).show()
            }else{
                if (value != null){
                    if (!value.isEmpty){
                        val documents = value.documents
                        posts.clear()
                        for (doc in documents){
                            val comment = doc.get("comment") as String
                            val userEmail = doc.get("userEmail") as String
                            val downloadUrl = doc.get("downloadUrl") as String
                            val id = doc.id

                            val post = Post(userEmail, comment, downloadUrl, id)
                            posts.add(post)
                        }
                        postAdapter.notifyDataSetChanged()
                    }
                }
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val menuInflater = MenuInflater(this)
        menuInflater.inflate(R.menu.tw_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.profile){
            // Profile
            val goProfile = Intent(this,ProfileActivity::class.java)
            startActivity(goProfile)
        }else if (item.itemId == R.id.add_post){
            // Add Post
            val addPost = Intent(this, UploadActivity::class.java)
            startActivity(addPost)
        }else if (item.itemId == R.id.log_out){
            // Log Out
            val alert = AlertDialog.Builder(this)
            alert.setTitle("Çıkış")
                .setMessage("Çıkış yapmak istediğinize emin misiniz?")
                .setPositiveButton("Evet", object: OnClickListener {
                    override fun onClick(p0: DialogInterface?, p1: Int) {
                        auth.signOut()
                        val logOut = Intent(this@FeedActivity, MainActivity::class.java)
                        startActivity(logOut)
                        finish()
                    }
                })
                .setNegativeButton("Hayır",null)
                .show()
        }

        return super.onOptionsItemSelected(item)
    }
}