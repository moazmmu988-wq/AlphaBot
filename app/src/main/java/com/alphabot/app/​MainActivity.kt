package com.alphabot.app

import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var aiEngine: AIEngine
    private lateinit var voiceEngine: VoiceEngine
    private lateinit var tvResponse: TextView
    private lateinit var btnListen: Button

    private val speechLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val results = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spokenText = results?.get(0) ?: ""
            
            // عرض الكلام اللي المستخدم قاله
            tvResponse.text = "أنت قلت: \"$spokenText\""
            
            // معالجة الأمر عبر محرك الذكاء الاصطناعي المصري
            val aiResponse = aiEngine.processQuery(spokenText)
            tvResponse.append("\n\nAlphaBot: $aiResponse")
            
            // نطق الرد بصوت المساعد
            voiceEngine.speak(aiResponse)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResponse = findViewById(R.id.tvResponse)
        btnListen = findViewById(R.id.btnListen)

        aiEngine = AIEngine(this)
        voiceEngine = VoiceEngine(this)

        // تفعيل الزرار عشان يفتح محرك التعرف على الصوت
        btnListen.setOnClickListener {
            startVoiceRecognition()
        }
    }

    private fun startVoiceRecognition() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ar-EG") // اللهجة المصرية
            putExtra(RecognizerIntent.EXTRA_PROMPT, "اسمعك يا باشا، امرني...")
        }
        try {
            speechLauncher.launch(intent)
        } catch (e: Exception) {
            tvResponse.text = "خطأ في تشغيل الميكروفون أوفلاين."
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        voiceEngine.shutdown()
    }
}
