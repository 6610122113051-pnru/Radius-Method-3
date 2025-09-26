package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    lateinit var editText: EditText
    lateinit var button: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var r : Double = 0.0
        editText = findViewById(R.id.edittext1)
        button = findViewById(R.id.button1)
        button.setOnClickListener {
            r = editText.text.toString().toDoubleOrNull() ?: 0.0
            var area = Class1.areaOfCirlce(r)
            Toast.makeText(applicationContext,
                "The area is $area",
                Toast.LENGTH_SHORT).show()
        }
    }
}