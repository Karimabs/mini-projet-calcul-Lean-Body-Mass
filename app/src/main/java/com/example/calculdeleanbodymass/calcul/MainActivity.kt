package com.example.calculdeleanbodymass.calcul

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.calculdeleanbodymass.Authentification.LoginActivity
import com.example.calculdeleanbodymass.database.DatabaseHelper
import com.example.calculdeleanbodymass.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import com.example.calculdeleanbodymass.R
import com.example.calculdeleanbodymass.historique.HistoryActivity
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        binding.btnCalculer.setOnClickListener {
            calculerLBM()
        }
        binding.btnHistorique.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }


        binding.btnLogout.setOnClickListener {

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }


    }

    private fun calculerLBM() {

        val poidsStr = binding.inputPoids.text.toString().trim()
        val tailleStr = binding.inputTaille.text.toString().trim()

        if (poidsStr.isEmpty() || tailleStr.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer le poids et la taille", Toast.LENGTH_SHORT).show()
            return
        }

        if (!binding.radioHomme.isChecked && !binding.radioFemme.isChecked) {
            Toast.makeText(this, "Veuillez sélectionner votre sexe", Toast.LENGTH_SHORT).show()
            return
        }

        val poids = poidsStr.toDouble()
        val taille = tailleStr.toDouble()
        val estHomme = binding.radioHomme.isChecked
        val sexe = if (estHomme) "Homme" else "Femme"

        var lbm = 0.0
        var estSatisfaisant = false

        val normeHomme = resources.getString(R.string.norme_lbm_homme).toDouble()
        val normeFemme = resources.getString(R.string.norme_lbm_femme).toDouble()


        if (estHomme) {
            lbm = (0.407 * poids) + (0.267 * taille) - 19.2
            estSatisfaisant = lbm >= normeHomme } else {
            lbm = (0.252 * poids) + (0.473 * taille) - 48.3
            estSatisfaisant = lbm >= normeFemme    }

        afficherResultat(lbm, estSatisfaisant)
        sauvegarderDansHistorique(poids, taille, sexe, lbm, estSatisfaisant)
    }

    private fun afficherResultat(lbm: Double, estSatisfaisant: Boolean) {
        binding.textResultat.visibility = View.VISIBLE

        // Formatage du texte
        val lbmFormate = String.format(Locale.getDefault(), "%.2f", lbm)

        if (estSatisfaisant) {
            binding.textResultat.text = "LBM : $lbmFormate kg\n<< Résultat satisfaisant >>"
            binding.textResultat.setTextColor(Color.parseColor("#2E7D32"))
        } else {
            binding.textResultat.text = "LBM : $lbmFormate kg\n<< Résultat à surveiller >>"
            binding.textResultat.setTextColor(Color.parseColor("#D32F2F"))
        }
    }

    private fun sauvegarderDansHistorique(poids: Double, taille: Double, sexe: String, lbm: Double, estSatisfaisant: Boolean) {
        val formatDate = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        val dateActuelle = formatDate.format(Date())
        val statut = if (estSatisfaisant) "Satisfaisant" else "À surveiller"

        val insere = dbHelper.insertHistory(dateActuelle, poids, taille, sexe, lbm, statut)
        if (!insere) {
            Toast.makeText(this, "Erreur lors de la sauvegarde dans l'historique", Toast.LENGTH_SHORT).show()
        }
    }
}