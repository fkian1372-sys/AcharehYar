package ir.acharehyar

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
        }
        val title = TextView(this).apply {
            text = "آچاره‌یار\n\nنسخه آزمایشی"
            textSize = 24f
            gravity = Gravity.CENTER
        }
        val status = TextView(this).apply { textSize = 16f; gravity = Gravity.CENTER; setPadding(0,24,0,24) }
        val toggle = Button(this)
        fun refresh() {
            status.text = if (Prefs.enabled(this)) "وضعیت: فعال\nبرای توقف، دکمه زیر را بزنید." else "وضعیت: متوقف\nابتدا دسترسی‌ها را فعال کنید."
            toggle.text = if (Prefs.enabled(this)) "توقف فوری" else "فعال‌کردن پذیرش خودکار"
        }
        val notif = Button(this).apply {
            text = "۱) دسترسی اعلان‌ها"
            setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        }
        val access = Button(this).apply {
            text = "۲) دسترسی سرویس کمکی"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        toggle.setOnClickListener { Prefs.setEnabled(this, !Prefs.enabled(this)); refresh() }
        box.addView(title); box.addView(status); box.addView(notif); box.addView(access); box.addView(toggle)
        setContentView(box)
        refresh()
    }
}
