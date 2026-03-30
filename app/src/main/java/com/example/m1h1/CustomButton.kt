package com.example.m1h1

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton

class CustomButton(context: Context, attrs: AttributeSet?) :
    AppCompatButton(context, attrs) {

    init {

        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.CustomButton)

        val btnColor = typedArray.getColor(
            R.styleable.CustomButton_buttonColor,
            Color.GRAY
        )

        val txtColor = typedArray.getColor(
            R.styleable.CustomButton_textColor,
            Color.WHITE
        )

        val text = typedArray.getString(R.styleable.CustomButton_buttonText)

        setBackgroundColor(btnColor)
        setTextColor(txtColor)

        if (text != null) {
            setText(text)
        }

        typedArray.recycle()
    }
}