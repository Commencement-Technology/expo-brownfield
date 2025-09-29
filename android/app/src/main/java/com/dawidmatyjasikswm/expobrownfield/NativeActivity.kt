package com.dawidmatyjasikswm.expobrownfield

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import android.widget.LinearLayout
import android.view.Gravity
import android.graphics.Color

class NativeActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.WHITE)
        }

        val helloText = TextView(this).apply {
            text = "Hello World"
            textSize = 24f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }

        val switchButton = Button(this).apply {
            text = "Switch to React Native"
            setOnClickListener {
                val intent = Intent(this@NativeActivity, MainActivity::class.java)
                intent.putExtra("SWITCH_TO_REACT", true)
                startActivity(intent)
                finish()
            }
        }

        layout.addView(helloText)
        layout.addView(switchButton)
        setContentView(layout)
    }
}