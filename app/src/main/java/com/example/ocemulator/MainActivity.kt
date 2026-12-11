package com.example.ocemulator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editUserId = findViewById<EditText>(R.id.editUserId)
        val editMessage = findViewById<EditText>(R.id.editMessage)
        val btnSend = findViewById<Button>(R.id.btnSend)
        val textReply = findViewById<TextView>(R.id.textReply)

        btnSend.setOnClickListener {
            val userId = editUserId.text.toString().trim()
            val message = editMessage.text.toString().trim()

            if (userId.isEmpty() || message.isEmpty()) {
                textReply.text = "user_id とメッセージを入力してください"
                return@setOnClickListener
            }

            btnSend.isEnabled = false
            textReply.text = "送信中..."

            lifecycleScope.launch(Dispatchers.IO) {
                // Java の Chat クラスをインスタンス化して同期通信を実行
                val chat = Chat(userId, message)
                val reply = chat.do_chat()

                withContext(Dispatchers.Main) {
                    textReply.text = reply
                    editMessage.text.clear()
                    btnSend.isEnabled = true
                }
            }
        }
    }
}