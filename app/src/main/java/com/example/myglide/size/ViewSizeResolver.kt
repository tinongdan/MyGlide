package com.example.myglide.size

import android.view.View
import androidx.core.view.doOnPreDraw

object ViewSizeResolver {

    fun getSize(
        view: View,
        action: (width: Int, height: Int) -> Unit
    ) {
        val width = view.width
        val height = view.height

        if (isSizeValid(width, height)) {
            action(width, height)
        } else {
            view.doOnPreDraw {
                val w = view.width
                val h = view.height
                action(w, h)
            }
        }
    }

    private fun isSizeValid(width: Int, height: Int) =
        width > 0 && height > 0
}