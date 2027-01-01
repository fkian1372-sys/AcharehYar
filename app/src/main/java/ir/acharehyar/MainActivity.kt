package ir.acharehyar

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val navy = Color.rgb(10, 18, 38)
    private val panel = Color.rgb(22, 34, 61)
    private val blue = Color.rgb(45, 125, 255)
    private val cyan = Color.rgb(55, 218, 225)
    private lateinit var status: TextView
    private lateinit var statusDot: View
    private lateinit var toggle: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = navy
        window.navigationBarColor = navy
        buildScreen()
        refresh()
    }

    private fun rounded(color: Int, radius: Float = 22f) =
        GradientDrawable().apply { setColor(color); cornerRadius = radius }

    private fun label(value: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(24), dp(22), dp(20))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(8, 16, 36), Color.rgb(17, 35, 70), Color.rgb(8, 16, 36)))
        }
        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, dp(24))
        }
        val mark = TextView(this).apply {
            text = "⚡"; textSize = 38f; gravity = Gravity.CENTER
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(blue, cyan)).apply { cornerRadius = dp(24).toFloat() }
            setTextColor(Color.WHITE); elevation = dp(8).toFloat()
        }
        brand.addView(mark, LinearLayout.LayoutParams(dp(76), dp(76)))
        brand.addView(label("آچاره‌یار", 29f, Color.WHITE, true).apply { setPadding(0, dp(15), 0, dp(4)) })
        brand.addView(label("دستیار هوشمند مدیریت سفارش‌ها", 13f, Color.rgb(166, 187, 220)))

        val statusCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = rounded(panel, dp(24).toFloat()); elevation = dp(5).toFloat()
        }
        statusCard.addView(label("وضعیت سرویس", 13f, Color.rgb(159, 181, 216)))
        val stateLine = LinearLayout(this).apply {
            gravity = Gravity.CENTER; orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(10), 0, dp(5))
        }
        statusDot = View(this).apply { background = rounded(Color.GRAY, 50f) }
        stateLine.addView(statusDot, LinearLayout.LayoutParams(dp(10), dp(10)).apply { marginEnd = dp(9) })
        status = label("", 20f, Color.WHITE, true)
        stateLine.addView(status); statusCard.addView(stateLine)
        statusCard.addView(label("کنترل پذیرش خودکار سفارش‌های آچاره", 12f, Color.rgb(159, 181, 216)))

        val settingsTitle = label("راه‌اندازی دسترسی‌ها", 16f, Color.WHITE, true).apply {
            gravity = Gravity.RIGHT; setPadding(0, dp(24), dp(4), dp(12))
        }
        val notif = actionButton("۱   دسترسی اعلان‌ها", "اعلان سفارش‌های جدید را شناسایی می‌کند") {
            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }
        val access = actionButton("۲   دسترسی سرویس کمکی", "برای انجام عملیات پذیرش در برنامه") {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
        toggle = Button(this).apply {
            textSize = 16f; typeface = Typeface.create("sans-serif", Typeface.BOLD)
            isAllCaps = false; setTextColor(Color.WHITE)
            background = GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, intArrayOf(blue, Color.rgb(25, 174, 220))).apply { cornerRadius = dp(18).toFloat() }
            setPadding(dp(12), dp(15), dp(12), dp(15))
            setOnClickListener { Prefs.setEnabled(this@MainActivity, !Prefs.enabled(this@MainActivity)); refresh() }
        }
        val note = label("برای عملکرد صحیح، هر دو دسترسی بالا را فعال کنید.", 11f, Color.rgb(145, 165, 198)).apply { setPadding(0, dp(17), 0, 0) }
        root.addView(brand)
        root.addView(statusCard, LinearLayout.LayoutParams(-1, dp(132)))
        root.addView(settingsTitle); root.addView(notif); root.addView(access)
        root.addView(toggle, LinearLayout.LayoutParams(-1, dp(58)).apply { topMargin = dp(18) })
        root.addView(note)
        setContentView(root)
    }

    private fun actionButton(title: String, subtitle: String, action: () -> Unit): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(18), dp(12), dp(18), dp(12))
            background = rounded(Color.rgb(26, 42, 72), dp(18).toFloat())
            isClickable = true; isFocusable = true
            setOnClickListener { action() }
        }
        box.addView(label(title, 15f, Color.WHITE, true).apply { gravity = Gravity.RIGHT })
        box.addView(label(subtitle, 11f, Color.rgb(157, 180, 215)).apply {
            gravity = Gravity.RIGHT; setPadding(0, dp(5), 0, 0)
        })
        return box
    }

    private fun refresh() {
        val enabled = Prefs.enabled(this)
        status.text = if (enabled) "فعال و آماده‌به‌کار" else "متوقف"
        statusDot.background = rounded(if (enabled) Color.rgb(52, 220, 145) else Color.rgb(255, 177, 72), 50f)
        toggle.text = if (enabled) "توقف فوری سرویس" else "فعال‌سازی پذیرش خودکار"
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}