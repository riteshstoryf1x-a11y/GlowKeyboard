package com.glowkeyboard.app

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.view.ViewGroup
import android.view.Gravity
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout

class GlowKeyboardService : InputMethodService() {

    private fun keyButton(
        text: String,
        action: () -> Unit,
        color: Int = Color.rgb(35, 35, 55)
    ): Button {
        val button = Button(this)
        button.text = text
        button.textSize = 17f
        button.setTextColor(Color.WHITE)
        button.typeface = Typeface.DEFAULT_BOLD
        button.isAllCaps = false

        val shape = GradientDrawable()
        shape.setColor(color)
        shape.cornerRadius = 14f
        shape.setStroke(2, Color.rgb(130, 70, 255))
        button.background = shape

        button.setOnClickListener { action() }

        val params = LinearLayout.LayoutParams(
            0,
            52,
            1f
        )
        params.setMargins(3, 4, 3, 4)
        button.layoutParams = params

        return button
    }

    override fun onCreateInputView(): View {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(5, 8, 5, 8)
        root.setBackgroundColor(Color.rgb(15, 12, 28))

        val rows = listOf(
            "1234567890",
            "qwertyuiop",
            "asdfghjkl",
            "zxcvbnm"
        )

        for (row in rows) {
            val line = LinearLayout(this)
            line.orientation = LinearLayout.HORIZONTAL
            line.gravity = Gravity.CENTER

            for (letter in row) {
                line.addView(
                    keyButton(letter.toString(), {
                        currentInputConnection?.commitText(
                            letter.toString(), 1
                        )
                    })
                )
            }

            root.addView(line)
        }

        val controls = LinearLayout(this)
        controls.orientation = LinearLayout.HORIZONTAL

        controls.addView(keyButton("⌫", {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }, Color.rgb(130, 35, 65)))

        controls.addView(keyButton("SPACE", {
            currentInputConnection?.commitText(" ", 1)
        }, Color.rgb(65, 35, 130)))

        controls.addView(keyButton("ENTER", {
            currentInputConnection?.commitText("\n", 1)
        }, Color.rgb(20, 100, 85)))

        root.addView(controls)

        return root
    }
}
