package com.contain.psnsniper

import android.app.Activity
import android.os.Bundle
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import kotlin.random.Random

class MainActivity : Activity() {

    private val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
    private val generated = mutableSetOf<String>()
    private lateinit var results: LinearLayout
    private lateinit var count: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 35, 28, 28)
            setBackgroundColor(Color.rgb(12, 15, 25))
        }

        val title = TextView(this).apply {
            text = "PSN 5-LETTER SNIPER"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        count = TextView(this).apply {
            text = "Generated: 0"
            textSize = 16f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val generate = Button(this).apply {
            text = "GENERATE 5-CHARACTER IDS"
            setOnClickListener { generateIds() }
        }

        results = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        layout.addView(title)
        layout.addView(count)
        layout.addView(generate)

        val scroll = ScrollView(this)
        scroll.addView(results)
        layout.addView(scroll)

        setContentView(layout)
    }

    private fun generateIds() {
        repeat(20) {
            var id: String
            do {
                id = (1..5).map {
                    alphabet[Random.nextInt(alphabet.length)]
                }.joinToString("")
            } while (id in generated)

            generated.add(id)
            addResult(id)
        }

        count.text = "Generated: ${generated.size}"
    }

    private fun addResult(id: String) {
        val row = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 8, 8, 8)
        }

        val name = TextView(this).apply {
            text = id
            textSize = 19f
            setTextColor(Color.WHITE)
        }

        val copy = Button(this).apply {
            text = "COPY"
            setOnClickListener {
                val clipboard = getSystemService(
                    Context.CLIPBOARD_SERVICE
                ) as ClipboardManager

                clipboard.setPrimaryClip(
                    ClipData.newPlainText("PSN ID", id)
                )
                Toast.makeText(
                    this@MainActivity,
                    "$id copied!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        row.addView(name, LinearLayout.LayoutParams(0, -2, 1f))
        row.addView(copy)
        results.addView(row)
    }
}
