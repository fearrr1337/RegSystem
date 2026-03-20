package com.example.syntax

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nickNameTextMain: EditText = findViewById(R.id.nickNameTextMain)
        val buttonEntrance: Button = findViewById(R.id.buttonEntrance)
        val passwordText: EditText = findViewById(R.id.PasswordTextMain)
        val registerText: TextView = findViewById(R.id.registerText)
        val politicCheckBox: CheckBox = findViewById(R.id.checkBox3)

        registerText.setOnClickListener {
            val entranceIntent = Intent(this, Register::class.java)
            startActivity(entranceIntent)
        }

        buttonEntrance.setOnClickListener {
            val nickname: String = nickNameTextMain.text.toString()
            val password: String = passwordText.text.toString()

            if (!politicCheckBox.isChecked) {
                Toast.makeText(this, "Примите условия политики конфиденциальности", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (nickname.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                // Toast - отвечает за всплывающие сообщения внизу экрана
            } else {
                if (AuthManager.USERS[nickname] == password) {
                    val intent = Intent(this, GameActivity::class.java)
                    intent.putExtra("name",nickname)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
                }
            }


        }


    }

}