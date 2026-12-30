package com.shai.pro

import android.app.Activity
import android.os.Bundle
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.graphics.Color
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private lateinit var wm: WindowManager
    private var floatingView: LinearLayout? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMainScreen()
    }

    private fun showMainScreen() {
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
        status.text = "\n\nStatus: Ready\n\nChart Scanner: Not Connected\n\nSignal: Demo Only"
        status.textSize = 17f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER
        layout.addView(status)

        val button = Button(this)
        button.text = "START FLOATING PANEL"
        button.setOnClickListener {
            if (Settings.canDrawOverlays(this)) {
                showFloatingPanel()
            } else {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        }
        layout.addView(button)

        setContentView(layout)
    }

    private fun showFloatingPanel() {
        if (floatingView != null) return

        wm = getSystemService(Context.WINDOW_SERVICE) as WindowManager

        val panel = LinearLayout(this)
        panel.orientation = LinearLayout.VERTICAL
        panel.setPadding(18, 14, 18, 14)
        panel.setBackgroundColor(Color.rgb(12, 35, 50))

        val heading = TextView(this)
        heading.text = "SH AI PRO"
        heading.textSize = 20f
        heading.setTextColor(Color.CYAN)
        heading.setTypeface(null, Typeface.BOLD)
        panel.addView(heading)

        val message = TextView(this)
        message.text = "Floating Panel Active\nScanner: Not Connected\nSignal: Demo Only"
        message.textSize = 15f
        message.setTextColor(Color.WHITE)
        panel.addView(message)

        val close = Button(this)
        close.text = "CLOSE"
        close.setOnClickListener {
            floatingView?.let {
                wm.removeView(it)
                floatingView = null
            }
        }
        panel.addView(close)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.START
        params.x = 30
        params.y = 150

        wm.addView(panel, params)
        floatingView = panel
    }
}
