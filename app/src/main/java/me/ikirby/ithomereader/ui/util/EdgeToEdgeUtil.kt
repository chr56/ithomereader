package me.ikirby.ithomereader.ui.util

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

fun applyContentWindowInsets(view: View?) {
    if (view == null) return
    val initialLeft = view.paddingLeft
    val initialTop = view.paddingTop
    val initialRight = view.paddingRight
    val initialBottom = view.paddingBottom

    ViewCompat.setOnApplyWindowInsetsListener(view) { view, windowInsets ->
        val barInsets = windowInsets.getInsets(
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        )
        val imeInsets = windowInsets.getInsets(WindowInsetsCompat.Type.ime())

        // AppCompat includes the action bar height in the top inset when the window is edge-to-edge.
        view.updatePadding(
            left = initialLeft + barInsets.left,
            top = initialTop + barInsets.top,
            right = initialRight + barInsets.right,
            bottom = initialBottom + maxOf(barInsets.bottom, imeInsets.bottom)
        )
        WindowInsetsCompat.CONSUMED
    }
    ViewCompat.requestApplyInsets(view)
}