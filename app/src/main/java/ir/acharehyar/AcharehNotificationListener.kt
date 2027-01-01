package ir.acharehyar

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class AcharehNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (!Prefs.enabled(this)) return
        val n = sbn.notification
        val extras = n.extras
        val title = extras.getCharSequence("android.title")?.toString().orEmpty()
        val body = extras.getCharSequence("android.text")?.toString().orEmpty()
        val big = extras.getCharSequence("android.bigText")?.toString().orEmpty()
        val content = "$title $body $big"
        val isAchareh = content.contains("آچاره", true) ||
                content.contains("achareh", true) ||
                content.contains("متخصصان", true)
        if (!isAchareh) return
        val pi = n.contentIntent ?: return
        try {
            Prefs.setTargetPackage(this, sbn.packageName)
            pi.send()
        } catch (_: Exception) { }
    }
}
