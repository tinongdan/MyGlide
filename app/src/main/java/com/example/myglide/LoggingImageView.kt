package com.example.myglide

import android.content.Context
import android.graphics.Canvas
import android.util.AttributeSet
import android.util.Log
import android.widget.ImageView

class LoggingImageView(context: Context, attrs: AttributeSet) : ImageView(context, attrs) {

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        log("onAttachedToWindow")
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)
        log("onMeasure width: $measuredWidth, height: $measuredHeight")
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        log("onLayout changed: $changed ($left, $top, $right, $bottom)")
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        log("onDraw canvas: $canvas")
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        log("onDetachedFromWindow")
    }


    companion object {
        private const val TAG = "LoggingImageViewLifecycle"
        private var nextId = 0
    }

    private val id = nextId++

    private fun log(event: String) {
        Log.d(TAG, "ImageView id $id -> $event")
    }
}