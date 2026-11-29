package com.alphabot.app

import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var aiEngine: AIEngine
    private lateinit var voiceEngine: VoiceEngine
    private lateinit var commandDictionary: EgyptianCommandDictionary

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        aiEngine = AIEngine(this)
        voiceEngine = VoiceEngine(this)
        commandDictionary = EgyptianCommandDictionary()

        val btnListen = findViewById<Button>(R.id.btnListen)
        val tvResponse = findViewById<TextView>(R.id.tvResponse)

        btnListen.setOnClickListener {
            startVoiceRecognition()
        }
    }

    private fun startVoiceRecognition() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ar-EG")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "اسمعك يا باشا، قول عايز إيه؟")
        }
        try {
            startActivityForResult(intent, 100)
        } catch (e: Exception) {
            // التعامل مع حالة عدم دعم الهاتف للبحث الصوتي
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val result = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spokenText = result?.get(0) ?: ""
            
            // معالجة الأمر باللهجة المصرية
            val actionOrResponse = commandDictionary.processEgyptianDialect(spokenText)
            voiceEngine.speak(actionOrResponse)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        voiceEngine.shutdown()
    }
}
