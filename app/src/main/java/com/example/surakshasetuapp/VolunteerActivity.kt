package com.example.surakshasetuapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class VolunteerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)

        textView.text =
            """
            Verified Volunteers
            
            • Ramesh
            • Suresh
            • Lakshmi
            • Village Youth Team
            """.trimIndent()

        textView.textSize = 22f

        setContentView(textView)
    }
}

