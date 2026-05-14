package com.example.surakshasetuapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SafeCircleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)

        textView.text =
            """
            Trusted Contacts
            1. Mother - 9876543210
            2. Father - 9876501234
            3. Neighbor - 9999999999
            4. Volunteer - 8888888888
            5. Friend - 7777777777
            """.trimIndent()

        textView.textSize = 20f

        setContentView(textView)
    }
}

