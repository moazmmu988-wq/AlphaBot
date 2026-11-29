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

        btnListen.setOnClickListener {
            val welcomeText = "أهلاً بيك يا باشا، أنا AlphaBot جاهز لتنفيذ أوامرك."
            tvResponse.text = welcomeText
            voiceEngine.speak(welcomeText)
        }
    }
}
