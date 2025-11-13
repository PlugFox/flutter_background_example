package tld.domain.background_heartbeat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import tld.domain.background_service.BackgroundService

class HeartbeatReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        println("[HeartbeatReceiver] Alarm triggered, restarting BackgroundService.")
        val serviceIntent = Intent(context, BackgroundService::class.java)
        context.startForegroundService(serviceIntent)
    }
}