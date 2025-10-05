package com.batuhanozdemir.twicetagram.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.batuhanozdemir.twicetagram.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    lateinit var email: String
    lateinit var password: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        supportActionBar?.hide()

        auth = Firebase.auth

        val currnetUser = auth.currentUser
        if (currnetUser != null){
            loginIntent()
        }
    }

    fun login(view: View){
        email = binding.mailText.text.toString()
        password = binding.passwordText.text.toString()

        if (email.isNotEmpty() && password.isNotEmpty()){
            auth.signInWithEmailAndPassword(email, password).addOnSuccessListener {
                loginIntent()
                Toast.makeText(this, "Giriş Yapıldı", Toast.LENGTH_LONG).show()
            }.addOnFailureListener {
                Toast.makeText(this, it.localizedMessage, Toast.LENGTH_LONG).show()
            }
        } else {
            Toast.makeText(this, "Lütfen e-posta ve şifre girin", Toast.LENGTH_LONG).show()
        }
    }

    fun register(view: View){
        email = binding.mailText.text.toString()
        password = binding.passwordText.text.toString()

        if (email.isNotEmpty() && password.isNotEmpty()){
            auth.createUserWithEmailAndPassword(email, password).addOnSuccessListener {
                //Success
                loginIntent()
                Toast.makeText(this, "Kayıt Başarılı", Toast.LENGTH_LONG).show()
            }.addOnFailureListener {
                Toast.makeText(this, it.localizedMessage, Toast.LENGTH_LONG).show()
            }
        }else {
            Toast.makeText(this, "Lütfen e-posta ve şifre girin", Toast.LENGTH_LONG).show()
        }
    }

    fun loginIntent(){
        val intent = Intent(this, FeedActivity::class.java)
        startActivity(intent)
        finish()
    }
}