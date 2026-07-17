package com.example.remoteserver

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder

/**
 * Foreground service placeholder.
 *
 * Stage 2 will replace the body of onStartCommand with the actual
 * tunnel bring-up (tailscaled in userspace-networking mode, or an
 * equivalent embedded solution), launched from here so it survives
 * app-switching and Doze. Kept deliberately inert for the first
 * CI-built, no-root test pass.
 */
class TunnelService : Service() {

    private val channelId = "tunnel_service_channel"

    override fun onCreate() {
        super.onCreate()
        createChannelIfNeeded()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notification = Notification.Builder(this, channelId)
            .setContentTitle("RemoteServer")
            .setContentText("Service active")
            .setSmallIcon(android.R.drawable.ic_menu_manage)
            .build()
        startForeground(1, notification)
        // TODO stage 2: bring up the tunnel here.
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createChannelIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Tunnel service",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}
