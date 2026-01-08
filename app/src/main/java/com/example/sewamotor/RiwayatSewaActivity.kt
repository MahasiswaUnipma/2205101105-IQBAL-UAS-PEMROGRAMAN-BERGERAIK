package com.example.sewamotor

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.sewamotor.adapter.RiwayatSewaAdapter
import com.example.sewamotor.database.AppDatabase
import kotlinx.coroutines.launch

class RiwayatSewaActivity : AppCompatActivity() {

    private lateinit var adapter: RiwayatSewaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat_sewa)

        val rvRiwayat = findViewById<RecyclerView>(R.id.rvRiwayat)
        rvRiwayat.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)

        // 🔥 ADAPTER DENGAN DELETE PER ITEM
        adapter = RiwayatSewaAdapter(emptyList()) { data ->
            AlertDialog.Builder(this)
                .setTitle("Hapus Riwayat")
                .setMessage("Hapus riwayat ${data.nama}?")
                .setPositiveButton("YA") { _, _ ->
                    lifecycleScope.launch {
                        db.riwayatSewaDao().deleteById(data.id)
                        val newData = db.riwayatSewaDao().getAll()
                        adapter.setData(newData)
                    }
                }
                .setNegativeButton("BATAL", null)
                .show()
        }

        rvRiwayat.adapter = adapter

        // LOAD DATA
        lifecycleScope.launch {
            val data = db.riwayatSewaDao().getAll()
            adapter.setData(data)
        }
    }
}
