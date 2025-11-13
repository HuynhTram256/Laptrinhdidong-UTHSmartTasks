package com.example.uthsmarttasks

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Ánh xạ các view
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtDOB = findViewById<EditText>(R.id.edtDOB)
        val btnBackProfile = findViewById<Button>(R.id.btnBackProfile)

        // Gán thông tin cố định
        edtName.setText("Huỳnh Trâm")
        edtEmail.setText("huyentram.2506@gmail.com")
        edtDOB.setText("25/06/2005")

        // Nút quay lại
        btnBackProfile.setOnClickListener {
            finish() // đóng Activity hiện tại
        }
    }

}


