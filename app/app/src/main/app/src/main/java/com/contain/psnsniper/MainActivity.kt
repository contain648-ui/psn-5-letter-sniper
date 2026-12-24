package com.contain.psnsniper

import android.app.Activity
import android.os.Bundle
import android.content.ClipboardManager
import android.content.ClipData
import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import kotlin.random.Random

class MainActivity : Activity() {

    private val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
    private val generated = linkedSetOf<String>()
    private lateinit var results: LinearLayout
    private lateinit var counter: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val root = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 32, 24, 24)
                setBackgroundColor(Color.rgb(15, 18, 30))
            }

            val title = TextView(this).apply {
                text = "PSN 5-LETTER SNIPER"
                textSize = 24f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
            }

            counter = TextView(this).apply {
                text = "Generated: 0"
                textSize = 16f
                gravity = Gravity.CENTER
                setTextColor(Color.GREEN)
            }

            val generate = Button(this).apply {
                text = "GENERATE 20 IDS"
                setOnClickListener { generateIds() }
            }

            results = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
            }

            val scroll = ScrollView(this).apply {
                addView(results)
            }

            root.addView(title)
            root.addView(counter)
            root.addView(generate)
            root.addView(scroll, LinearLayout.LayoutParams(
                -1, 0, 1f
            ))

            setContentView(root)

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Startup error: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
            throw e
        }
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

        counter.text = "Generated: ${generated.size}"
    }

    private fun addResult(id: String) {
        val row = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 8, 8, 8)
        }

        val name = TextView(this).apply {
            text = id
            textSize = 20f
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
                    "Copied $id",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        row.addView(name, LinearLayout.LayoutParams(0, -2, 1f))
        row.addView(copy)
        results.addView(row)
    }
}
