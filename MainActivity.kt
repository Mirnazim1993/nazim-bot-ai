package com.nazimbot.ai

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private lateinit var status: TextView
    private lateinit var message: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(28, 36, 28, 28)
            setBackgroundColor(0xFF101827.toInt())
        }

        val title = TextView(this).apply {
            text = "NAZIM BOT AI"
            textSize = 27f
            setTextColor(0xFF70B7FF.toInt())
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        layout.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "Azərbaycan dilində virtual köməkçi"
            textSize = 15f
            setTextColor(0xFFE5E7EB.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 22)
        }
        layout.addView(subtitle, matchWrap())

        status = TextView(this).apply {
            text = "Səs sistemi hazırlanır..."
            textSize = 14f
            setTextColor(0xFFB8C3D1.toInt())
            setPadding(0, 0, 0, 16)
        }
        layout.addView(status, matchWrap())

        message = EditText(this).apply {
            hint = "Oxunacaq elanı buraya yaz"
            textSize = 16f
            setTextColor(0xFFFFFFFF.toInt())
            setHintTextColor(0xFF9CA3AF.toInt())
            setPadding(16, 14, 16, 14)
            setMinLines(3)
            gravity = Gravity.TOP
            setBackgroundColor(0xFF263449.toInt())
        }
        layout.addView(message, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ))

        addButton(layout, "Mətni səsləndir") {
            val text = message.text.toString().trim()
            if (text.isNotEmpty()) speak(text) else toast("Əvvəlcə mətn yaz.")
        }
        addButton(layout, "Salamlaşma elanını oxu") {
            speak("Salam, hər kəsə xoş gəlmisiniz! Mən Nazim Bot, virtual köməkçinizəm.")
        }
        addButton(layout, "Otaq elanı nümunəsi") {
            speak("Diqqət, hörmətli iştirakçılar. Zəhmət olmasa otaq qaydalarına əməl edin.")
        }
        addButton(layout, "Səsi dayandır") {
            tts?.stop()
            toast("Səs dayandırıldı.")
        }

        val note = TextView(this).apply {
            text = "\nQeyd: Bu ilkin versiya müstəqil işləyir. WePlay hesabına qoşulmur və otaqda avtomatik danışmır. Bunun üçün platformanın icazəli inteqrasiyası tələb olunur."
            textSize = 13f
            setTextColor(0xFFB8C3D1.toInt())
        }
        layout.addView(note, matchWrap())
        setContentView(ScrollView(this).apply { addView(layout) })
    }

    private fun addButton(parent: LinearLayout, label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            textSize = 15f
            isAllCaps = false
            setOnClickListener { action() }
        }
        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        )
        params.topMargin = 12
        parent.addView(button, params)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
    )

    override fun onInit(result: Int) {
        if (result == TextToSpeech.SUCCESS) {
            val languageResult = tts?.setLanguage(Locale("az", "AZ"))
            ttsReady = languageResult != TextToSpeech.LANG_MISSING_DATA &&
                    languageResult != TextToSpeech.LANG_NOT_SUPPORTED
            if (ttsReady) {
                // Android uses the installed speech engine's available voice.
                // A male voice is selected only if the engine exposes one.
                val voices = tts?.voices ?: emptySet<Voice>()
                val maleVoice = voices.firstOrNull {
                    it.locale.language == "az" &&
                    (it.name.contains("male", true) || it.name.contains("man", true))
                }
                if (maleVoice != null) tts?.voice = maleVoice
                status.text = if (maleVoice != null)
                    "Səs hazırdır: kişi səsi seçildi."
                else
                    "Səs hazırdır. Kişi səsi cihazın TTS seçimindən asılıdır."
            } else {
                status.text = "Azərbaycan dili səsi cihazda mövcud deyil. TTS dil paketini yoxlayın."
            }
        } else {
            status.text = "Mətn-səs xidməti başlatmaq mümkün olmadı."
        }
    }

    private fun speak(text: String) {
        if (!ttsReady) {
            toast("Səs sistemi hazır deyil. Telefonun TTS parametrlərini yoxlayın.")
            return
        }
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "nazim_bot_utterance")
    }

    private fun toast(text: String) =
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
