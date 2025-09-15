package com.example.finalproject

import android.content.Intent
import android.graphics.Color            // ADDED
import android.os.Bundle
import android.view.View               // ADDED
import android.widget.*                // ADDED (Spinner, ArrayAdapter, etc.)
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    @Inject lateinit var apiService: ApiService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // --- ADDED: Spinner setup (no arrays.xml needed) ---
        val spCity = findViewById<Spinner>(R.id.spCity)
        val cities = arrayOf("Sydney", "Footscray", "Brisbane")
        spCity.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            cities
        )
        spCity.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                // Friendly inline info (light blue)
                tvResult.apply {
                    text = "ℹ️ Campus set to ${cities[position]}"
                    setBackgroundColor(Color.parseColor("#E3F2FD"))
                    setTextColor(Color.parseColor("#0D47A1"))
                    visibility = View.VISIBLE
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) { /* no-op */ }
        }

        // --- ADDED: helpers for friendly banners ---
        fun showSuccess(msg: String) {
            tvResult.apply {
                text = "✅ $msg"
                setBackgroundColor(Color.parseColor("#E8F5E9")) // pale green
                setTextColor(Color.parseColor("#1B5E20"))
                visibility = View.VISIBLE
            }
        }
        fun showError(msg: String) {
            tvResult.apply {
                text = "❌ $msg"
                setBackgroundColor(Color.parseColor("#FFEBEE")) // pale red
                setTextColor(Color.parseColor("#B71C1C"))
                visibility = View.VISIBLE
            }
        }

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val city = spCity.selectedItem?.toString() ?: ""

            // Basic UX: clear previous banner
            tvResult.visibility = View.GONE

            // Slightly nicer validation (still minimal change)
            if (username.isEmpty()) {
                showError("Please enter your first name.")
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                showError("Please enter your student ID.")
                return@setOnClickListener
            }

            // Call your API exactly as before
            apiService.login(LoginRequest(username, password))
                .enqueue(object: Callback<LoginResponse> {
                    override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                        if (response.isSuccessful) {
                            val keypass = response.body()?.keypass ?: ""
                            showSuccess("Welcome $username from $city! Logging you in…")
                            val intent = Intent(this@MainActivity, DashboardActivity::class.java)
                            intent.putExtra("keypass", keypass)
                            startActivity(intent)
                        } else {
                            showError("Login failed: ${response.code()}")
                        }
                    }

                    override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                        showError("Network error: ${t.localizedMessage}")
                    }
                })
        }
    }
}
