package com.example.retrofitglide

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitglide.api.ApiConfig
import com.example.retrofitglide.user.UserAdapter
import com.example.retrofitglide.user.UserResponse

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    // ... inisialisasi RecyclerView & Adapter ...
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup RecyclerView...
    val rvUsers: RecyclerView = findViewById(R.id.rvUsers)
        adapter = UserAdapter(arrayListOf())
        rvUsers.adapter = adapter
        rvUsers.layoutManager = LinearLayoutManager(this)

        // Panggil Fungsi Ambil Data
        getDataFromApi()
    }

    private fun getDataFromApi() {
        val client = ApiConfig.getApiService().getListUsers()

        // Enqueue berjalan secara Asynchronous (Background Thread)
        client.enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        // Masukkan data ke Adapter
                        adapter.setData(responseBody.data)
                    }
                } else {
                    Log.e("Main", "onResponse: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                Log.e("Main", "onFailure: ${t.message}")
                Toast.makeText(this@MainActivity, "Gagal koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
