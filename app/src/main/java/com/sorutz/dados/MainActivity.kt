package com.sorutz.dados

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.SeekBar
import android.widget.TextView
import kotlin.random.Random

/**
 * Dados del Waaagh: tirador de dados de 6 caras para partidas de mesa.
 * Sin dependencias externas: solo el SDK de Android.
 */
class MainActivity : Activity() {

    private var diceCount = 5
    private lateinit var countLabel: TextView
    private lateinit var resultLabel: TextView
    private lateinit var summaryLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(48, 64, 48, 48)
            setBackgroundColor(Color.rgb(24, 38, 22))
        }

        val title = TextView(this).apply {
            text = "🎲 Dados del Waaagh"
            textSize = 30f
            setTextColor(Color.rgb(245, 239, 224))
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "Tira dados de 6 caras para tus partidas"
            textSize = 16f
            setTextColor(Color.rgb(190, 205, 180))
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 48)
        }
        root.addView(subtitle)

        countLabel = TextView(this).apply {
            textSize = 20f
            setTextColor(Color.rgb(245, 239, 224))
            gravity = Gravity.CENTER
        }
        root.addView(countLabel)

        val seek = SeekBar(this).apply {
            max = 29
            progress = diceCount - 1
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) {
                    diceCount = value + 1
                    updateCountLabel()
                }
                override fun onStartTrackingTouch(bar: SeekBar?) {}
                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        root.addView(seek, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { setMargins(0, 16, 0, 32) })

        val rollButton = Button(this).apply {
            text = "¡Tirar!"
            textSize = 22f
            setOnClickListener { roll() }
        }
        root.addView(rollButton, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ))

        resultLabel = TextView(this).apply {
            text = "—"
            textSize = 34f
            setTextColor(Color.rgb(255, 214, 90))
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(0, 56, 0, 16)
        }
        root.addView(resultLabel)

        summaryLabel = TextView(this).apply {
            text = "Pulsa «¡Tirar!» para empezar"
            textSize = 17f
            setTextColor(Color.rgb(220, 228, 210))
            gravity = Gravity.CENTER
        }
        root.addView(summaryLabel)

        updateCountLabel()
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun updateCountLabel() {
        countLabel.text = if (diceCount == 1) "1 dado" else "$diceCount dados"
    }

    private fun roll() {
        val results = List(diceCount) { Random.nextInt(1, 7) }
        val faces = mapOf(1 to "⚀", 2 to "⚁", 3 to "⚂", 4 to "⚃", 5 to "⚄", 6 to "⚅")
        resultLabel.text = results.joinToString(" ") { faces[it] ?: it.toString() }
        val sixes = results.count { it == 6 }
        val ones = results.count { it == 1 }
        summaryLabel.text = "Suma: ${results.sum()} · Seises: $sixes · Unos: $ones\n" +
            results.joinToString(", ")
    }
}
