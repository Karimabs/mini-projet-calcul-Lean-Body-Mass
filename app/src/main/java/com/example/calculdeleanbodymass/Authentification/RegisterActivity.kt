package com.example.calculdeleanbodymass.Authentification
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.calculdeleanbodymass.database.DatabaseHelper
import com.example.calculdeleanbodymass.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)


        binding.btnRegister.setOnClickListener {
            val email = binding.etEmailRegister.text.toString().trim()
            val password = binding.etPasswordRegister.text.toString().trim()
            val confirmPassword = binding.etConfirmPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(this, "Les mots de passe ne correspondent pas", Toast.LENGTH_SHORT).show()
            } else {

                val isInserted = dbHelper.insertUser(email, password)
                if (isInserted) {
                    Toast.makeText(this, "Inscription réussie !", Toast.LENGTH_SHORT).show()

                    finish()
                } else {
                    Toast.makeText(this, "Erreur : cet email existe  déjà", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.tvGoToLogin.setOnClickListener {
            finish()  }
    }
}