package com.alphabot.app

class EgyptianCommandDictionary {

    private val commands = mapOf(
        "افتح الواي فاي" to "جاري تنفيذ أمرك يا باشا وفتح الواي فاي حالاً.",
        "قفل الواي فاي" to "أمرك يا غالي، جاري إغلاق الواي فاي.",
        "عامل إيه" to "أنا تمام التمام يا باشا، جاهز أخدمك في أي وقت أوفلاين.",
        "اسمك إيه" to "أنا AlphaBot، مساعدك الشخصي السيبراني الخارق.",
        "اضاءة الشاشة" to "حاضر يا باشا، جاري ضبط إضاءة الشاشة."
    )

    fun findCommand(query: String): String? {
        val cleanQuery = query.trim()
        for ((key, value) in commands) {
            if (cleanQuery.contains(key, ignoreCase = true)) {
                return value
            }
        }
        return null
    }
}
