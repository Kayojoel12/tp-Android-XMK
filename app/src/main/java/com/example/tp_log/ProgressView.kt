package com.example.tp_log

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.min

class ProgressView(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    var progression = 0
        set(value) {
            field = value.coerceIn(0, 100)
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val density = resources.displayMetrics.density
        val cx = width / 2f
        val cy = height / 2f
        val stroke = 12f * density
        val radius = (min(width, height) / 2f - stroke).coerceAtLeast(0f)
        paint.color = Color.LTGRAY
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 12f
        canvas.drawCircle(cx, cy, radius, paint)

        // Couleur selon le seuil : rouge < 30 %, orange < 70 %, bleu ensuite, vert à 100 %
        val couleur = when {
            progression >= 100 -> Color.rgb(22, 128, 61)
            progression >= 70 -> Color.rgb(6, 73, 140)
            progression >= 30 -> Color.rgb(217, 119, 6)
            else -> Color.rgb(200, 30, 30)
        }
        paint.color = couleur
        canvas.drawArc(cx-radius, cy-radius, cx+radius, cy+radius,
            -90f, 360f * progression / 100f, false, paint)
        paint.style = Paint.Style.FILL
        paint.textSize = 24f * resources.displayMetrics.scaledDensity
        paint.textAlign = Paint.Align.CENTER
        paint.color = couleur
        canvas.drawText("$progression %", cx, cy - (paint.ascent() + paint.descent()) / 2f, paint)
    }
}
