
package com.example.juicetracker.ui.homescreen

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.TextView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun AdBanner(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            TextView(context).apply {
                text = "🍊 Nước ép mỗi ngày\nTươi ngon – Tốt cho sức khỏe"
                textSize = 16f
                gravity = Gravity.CENTER
                setTextColor(Color.parseColor("#1B5E20"))
                setTypeface(null, Typeface.BOLD)
                setPadding(24, 24, 24, 24)

                background = GradientDrawable().apply {
                    setColor(Color.parseColor("#E8F5E9"))
                    cornerRadius = 24f
                }
            }
        }
    )
}
