package com.example.remoteserver

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * MVP shell for the remote test-server companion app.
 *
 * Stage 1 (this build): no root, no tunnel yet — just proves the
 * CI pipeline (GitHub Actions -> APK -> adb install) end to end,
 * plus a foreground service that stays alive so we can build the
 * real tunnel logic (tailscaled userspace-networking, etc.) on top
 * of a known-working skeleton in stage 2.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }

        statusText = TextView(this).apply {
            text = "Service: stopped"
            textSize = 18f
        }

        val startButton = Button(this).apply {
            text = "Start service"
            setOnClickListener {
                startForegroundService(Intent(this@MainActivity, TunnelService::class.java))
                statusText.text = "Service: running"
            }
        }

        val stopButton = Button(this).apply {
            text = "Stop service"
            setOnClickListener {
                stopService(Intent(this@MainActivity, TunnelService::class.java))
                statusText.text = "Service: stopped"
            }
        }

        root.addView(statusText)
        root.addView(startButton)
        root.addView(stopButton)
        setContentView(root)
    }
}
