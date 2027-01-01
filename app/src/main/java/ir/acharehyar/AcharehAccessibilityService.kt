package ir.acharehyar

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.os.SystemClock

class AcharehAccessibilityService : AccessibilityService() {
    private var lastClickAt = 0L

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null || !Prefs.enabled(this)) return
        val expected = Prefs.targetPackage(this)
        val current = event.packageName?.toString().orEmpty()
        if (expected.isBlank() || current != expected) return
        if (SystemClock.elapsedRealtime() - lastClickAt < 8000) return

        val root = rootInActiveWindow ?: return
        val candidates = listOf("فعال کار", "قبول انجام کار", "پذیرش کار")
        val node = findButton(root, candidates) ?: return
        if (node.isEnabled && node.isClickable) {
            val clicked = node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            if (clicked) lastClickAt = SystemClock.elapsedRealtime()
        }
    }

    private fun findButton(node: AccessibilityNodeInfo, labels: List<String>): AccessibilityNodeInfo? {
        val text = node.text?.toString().orEmpty()
        val desc = node.contentDescription?.toString().orEmpty()
        if ((node.isClickable || node.isCheckable) &&
            labels.any { text.contains(it, true) || desc.contains(it, true) }) return node
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val found = findButton(child, labels)
            if (found != null) return found
        }
        return null
    }

    override fun onInterrupt() {}
}
