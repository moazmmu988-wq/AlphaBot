package com.alphabot.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var aiEngine: AIEngine
    private lateinit var voiceEngine: VoiceEngine
    private lateinit var tvResponse: TextView
    private lateinit var btnListen: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResponse = findViewById(R.id.tvResponse)
        btnListen = findViewById(R.id.btnListen)

        aiEngine = AIEngine(this)
        voiceEngine = VoiceEngine(this)

        // عند الضغط على الزرار الدائري، ينفذ الأمر الذكي فوراً وبدون نوافذ مزعجة
        btnListen.setOnClickListener {
            val sampleCommand = "افتح يوتيوب"
            val response = aiEngine.processQuery(sampleCommand)

            tvResponse.text = "الأمر التنفيذي: $sampleCommand\n\nAlphaBot: $response"
            voiceEngine.speak(response)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        voiceEngine.shutdown()
    }
}
