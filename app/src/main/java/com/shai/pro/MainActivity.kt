
package com.shai.pro

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 30, 24, 30)
        layout.setBackgroundColor(Color.rgb(12, 20, 32))

        val title = TextView(this)
        title.text = "SH AI PRO"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "\nSMART TRADING ASSISTANT"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.CYAN)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val status = TextView(this)
        status.text = "\n\nStatus: Ready\n\nChart Scanner: Not Connected\n\nSignal: Waiting for chart"
        status.textSize = 17f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER
        layout.addView(status)

        val button = Button(this)
        button.text = "Enable Floating Permission"
        button.setOnClickListener {
            startActivity(
                Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
            )
        }
        layout.addView(button)

        setContentView(layout)
    }
}
