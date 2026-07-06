package com.example.calculdeleanbodymass.Authentification

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.calculdeleanbodymass.calcul.MainActivity
import com.example.calculdeleanbodymass.databinding.ActivityLoginBinding
import com.example.calculdeleanbodymass.database.DatabaseHelper

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var dbHelper: DatabaseHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmailLogin.text.toString().trim()
            val password = binding.etPasswordLogin.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            } else {
                val isValidUser = dbHelper.checkUser(email, password)
                if (isValidUser) {
                    Toast.makeText(this, "Connexion réussie", Toast.LENGTH_SHORT).show()

                     val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Identifiants incorrects", Toast.LENGTH_SHORT).show()
                }
            }
        }


        binding.tvGoToRegister.setOnClickListener {
             val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}