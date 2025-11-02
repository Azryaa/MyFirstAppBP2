package com.example.myfirstappbp2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var mahasiswaAdapter: MahasiswaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        //  1. Ini data yang bakal tampil
        val dataMahasiswa = listOf(
            Mahasiswa("Fahmi", "23.12.2973"),
            Mahasiswa("Yujin", "23.12.2978"),
            Mahasiswa("Chaewon", "23.12.2983"),
            Mahasiswa("Kazuha", "23.12.2889"),
            Mahasiswa("seolhyun", "23.12.2877")
        )
        // 2. Inisialisasi RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        mahasiswaAdapter = MahasiswaAdapter(dataMahasiswa)

        // 3. Atur LayoutManager
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = mahasiswaAdapter
    }
}
