package com.alphabot.app

import android.content.Context
import android.content.Intent

class EgyptianCommandDictionary(private val context: Context) {

    fun findAndExecuteCommand(query: String): String {
        val cleanQuery = query.trim()

        return when {
            cleanQuery.contains("افتح يوتيوب", ignoreCase = true) -> {
                openApp("com.google.android.youtube")
                "جاري فتح يوتيوب يا باشا."
            }
            cleanQuery.contains("افتح واتساب", ignoreCase = true) -> {
                openApp("com.whatsapp")
                "أمرك يا غالي، جاري فتح الواتساب."
            }
            cleanQuery.contains("افتح المتصفح", ignoreCase = true) || cleanQuery.contains("جوجل", ignoreCase = true) -> {
                openApp("com.android.chrome")
                "حاضر، فتحت جوجل كروم."
            }
            cleanQuery.contains("عامل إيه", ignoreCase = true) -> "أنا تمام التمام وشغال في الخلفية لأمرك يا باشا."
            cleanQuery.contains("اسمك إيه", ignoreCase = true) -> "أنا AlphaBot، مساعدك السيبراني الذكي."
            else -> "يا باشا أنا سامعك بس محتاج تدربني أكتر على الأمر ده أوفلاين!"
        }
    }

    private fun openApp(packageName: String) {
        try {
            val intent = context.packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }
        } catch (e: Exception) {
            // تجاهل الخطأ في حال عدم تثبيت التطبيق المستهدف
        }
    }
}
