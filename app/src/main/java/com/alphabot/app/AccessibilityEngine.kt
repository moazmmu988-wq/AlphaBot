package com.alphabot.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AccessibilityEngine : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // مراقبة أحداث الشاشة والعمل في الخلفية بصمت
    }

    override fun onInterrupt() {}
}
