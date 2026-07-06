package com.example.calculdeleanbodymass.historique

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.calculdeleanbodymass.model.HistoryModel
import com.example.calculdeleanbodymass.database.DatabaseHelper
import com.example.calculdeleanbodymass.databinding.ActivityHistoryBinding
import com.example.calculdeleanbodymass.historique.HistoryActivity
import com.example.calculdeleanbodymass.history.HistoryAdapter

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private lateinit var dbHelper: DatabaseHelper
    private lateinit var adapter: HistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        val historyList = dbHelper.getAllHistory()

        adapter = HistoryAdapter(historyList) { itemToDelete ->

            val deleted = dbHelper.deleteHistoryItem(itemToDelete.id)
            if (deleted) {
                Toast.makeText(this, "Élément supprimé", Toast.LENGTH_SHORT).show()

                adapter.updateData(dbHelper.getAllHistory())
            }
        }

        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = adapter
    }
}