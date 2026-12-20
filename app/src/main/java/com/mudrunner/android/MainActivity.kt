package com.mudrunner.android

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(25, 30, 25)
        window.navigationBarColor = Color.BLACK

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(30, 35, 30))
        }

        val title = TextView(this).apply {
            text = "MUDRUNNER"
            textSize = 34f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "ANDROID PORT"
            textSize = 18f
            setTextColor(Color.rgb(170, 180, 150))
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Порт әзірленуде..."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "ОЙЫН ФАЙЛДАРЫН ТЕКСЕРУ"
            setOnClickListener {
                status.text = "Ойын қозғалтқышын бейімдеу қажет."
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
