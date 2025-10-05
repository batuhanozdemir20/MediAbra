package com.batuhanozdemir.twicetagram.view

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.batuhanozdemir.twicetagram.R
import com.batuhanozdemir.twicetagram.adapter.PostAdapter
import com.batuhanozdemir.twicetagram.adapter.ProfileAdapter
import com.batuhanozdemir.twicetagram.databinding.ActivityProfileBinding
import com.batuhanozdemir.twicetagram.model.Post
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private lateinit var myPosts: ArrayList<Post>
    private lateinit var postAdapter: ProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        supportActionBar?.hide()

        auth = Firebase.auth
        db = Firebase.firestore
        myPosts = ArrayList()
        val currentUser = auth.currentUser!!
        val currentUserString = currentUser.email.toString()

        val userName = currentUserString.substring(0,currentUserString.indexOf("@")).uppercase()

        binding.userTextView.text = userName

        getData()

        binding.recyclerViewProfile.layoutManager = LinearLayoutManager(this)
        postAdapter = ProfileAdapter(myPosts)
        binding.recyclerViewProfile.adapter = postAdapter
    }

    private fun getData(){
        db.collection("Posts").orderBy("date", Query.Direction.DESCENDING).addSnapshotListener { value, error ->
            if (error != null){
                Toast.makeText(this, error.localizedMessage, Toast.LENGTH_LONG).show()
            }else{
                if (value != null){
                    if (!value.isEmpty){
                        val documents = value.documents
                        myPosts.clear()
                        val user = auth.currentUser!!
                        val myDocs = documents.filter { it.get("userEmail") as String == user.email }
                        for (doc in myDocs){
                            val comment = doc.get("comment") as String
                            val userEmail = doc.get("userEmail") as String
                            val downloadUrl = doc.get("downloadUrl") as String
                            val postID = doc.id

                            val post = Post(userEmail, comment, downloadUrl, postID)
                            myPosts.add(post)
                        }
                        postAdapter.notifyDataSetChanged()
                    }
                }
            }
        }
    }
}