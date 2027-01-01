package ir.acharehyar

import android.content.Context

object Prefs {
    private const val FILE = "acharehyar"
    private const val ENABLED = "enabled"
    private const val TARGET_PACKAGE = "target_package"
    fun enabled(c: Context) = c.getSharedPreferences(FILE, 0).getBoolean(ENABLED, false)
    fun setEnabled(c: Context, v: Boolean) = c.getSharedPreferences(FILE, 0).edit().putBoolean(ENABLED, v).apply()
    fun targetPackage(c: Context) = c.getSharedPreferences(FILE, 0).getString(TARGET_PACKAGE, "") ?: ""
    fun setTargetPackage(c: Context, v: String) = c.getSharedPreferences(FILE, 0).edit().putString(TARGET_PACKAGE, v).apply()
}
