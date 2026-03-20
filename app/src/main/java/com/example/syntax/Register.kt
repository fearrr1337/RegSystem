package com.example.syntax

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



object AuthManager {
    val USERS: MutableMap<String, String> = HashMap()
}

class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val NickNameText: EditText = findViewById(R.id.NickNameText)
        val PasswordText: EditText = findViewById(R.id.PasswordText)
        val ConfirmPasswordText: EditText = findViewById(R.id.ConfirmPasswordText)
        val ConfirmButton: Button = findViewById(R.id.ConfirmButton)
        val BackButton: ImageButton = findViewById(R.id.BackButton1)
        val CheckBoxPolitic: CheckBox = findViewById(R.id.checkBox)
        val CheckBoxDistribution: CheckBox = findViewById(R.id.checkBox2)

        BackButton.setOnClickListener {
            finish()
        }



        ConfirmButton.setOnClickListener {
            val nickname: String = NickNameText.text.toString()
            val password1: String = PasswordText.text.toString()
            val password2: String = ConfirmPasswordText.text.toString()

            if (nickname.isEmpty() || password1.isEmpty()) {
                Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!CheckBoxPolitic.isChecked) {
                Toast.makeText(this, "Примите условия политики конфиденциальности", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!CheckBoxDistribution.isChecked) {
                Toast.makeText(this, "Подпишитесь на рассылку", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (password1 != password2) {
                Toast.makeText(this,"Пароли не совпадают!", Toast.LENGTH_SHORT).show()
            }

            else {
                AuthManager.USERS[nickname] = password1
                Toast.makeText(this, "Пользователь $nickname успешно добавлен", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }




}