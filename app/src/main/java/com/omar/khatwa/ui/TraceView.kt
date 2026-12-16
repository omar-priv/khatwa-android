package com.omar.khatwa.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PathEffect
import android.util.AttributeSet
import android.view.View

class TraceView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val basePaint = Paint().apply {
        color = Color.parseColor("#C1CFC1")
        alpha = 56
        style = Paint.Style.STROKE
        strokeWidth = 4f
        strokeCap = Paint.Cap.ROUND
    }

    private val segPaint = Paint().apply {
        color = Color.parseColor("#D4E867")
        style = Paint.Style.STROKE
        strokeWidth = 5.5f
        strokeCap = Paint.Cap.ROUND
    }

    private val nodePaint = Paint().apply {
        style = Paint.Style.FILL
        strokeCap = Paint.Cap.ROUND
    }

    private val flagPaint = Paint().apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#D4E867")
    }

    private val basePath = Path().apply {
        moveTo(300f, 62f)
        cubicTo(282f, 62f, 258f, 24f, 226f, 24f)
        cubicTo(194f, 24f, 184f, 66f, 152f, 66f)
        cubicTo(120f, 66f, 110f, 28f, 78f, 28f)
        cubicTo(60f, 28f, 46f, 40f, 30f, 46f)
    }

    private val segments = listOf(
        floatArrayOf(300f, 62f, 282f, 62f, 258f, 24f, 226f, 24f),
        floatArrayOf(226f, 24f, 194f, 24f, 184f, 66f, 152f, 66f),
        floatArrayOf(152f, 66f, 120f, 66f, 110f, 28f, 78f, 28f),
        floatArrayOf(78f, 28f, 60f, 28f, 46f, 40f, 30f, 46f)
    )

    private val nodes = listOf(
        floatArrayOf(300f, 62f),
        floatArrayOf(226f, 24f),
        floatArrayOf(152f, 66f),
        floatArrayOf(78f, 28f)
    )

    private val flag = floatArrayOf(30f, 46f)

    private var doneCount = 0
    private var total = 4

    private val dashEffect = android.graphics.DashPathEffect(floatArrayOf(2f, 8f), 0f)

    init {
        basePaint.pathEffect = dashEffect
    }

    fun setProgress(done: Int, total: Int) {
        doneCount = done.coerceAtLeast(0).coerceAtMost(total)
        this.total = total
        invalidate()
    }

    private fun litSegments(leading: Int, total: Int): Int =
        when {
            leading <= 0 -> 0
            leading >= total -> total
            else -> leading - 1
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        val sx = w / 320f
        val sy = h / 96f
        fun tx(x: Float) = x * sx
        fun ty(y: Float) = y * sy

        canvas.drawPath(basePath, basePaint)

        val lit = litSegments(doneCount, total)
        for (i in segments.indices) {
            if (i < lit) {
                val d = segments[i]
                val p = Path().apply {
                    moveTo(d[0], d[1])
                    cubicTo(d[2], d[3], d[4], d[5], d[6], d[7])
                }
                canvas.drawPath(p, segPaint)
            }
        }

        val nr = 10f * sx
        for (i in nodes.indices) {
            val p = nodes[i]
            val done = i < doneCount
            if (done) {
                nodePaint.color = Color.parseColor("#D4E867")
                nodePaint.alpha = 255
            } else {
                nodePaint.color = Color.parseColor("#10261B")
                nodePaint.alpha = (0.16f * 255).toInt()
            }
            canvas.drawCircle(tx(p[0]), ty(p[1]), nr, nodePaint)
            if (!done) {
                nodePaint.color = Color.parseColor("#10261B")
                nodePaint.alpha = (0.24f * 255).toInt()
                nodePaint.style = Paint.Style.STROKE
                nodePaint.strokeWidth = 2f
                canvas.drawCircle(tx(p[0]), ty(p[1]), nr * 0.9f, nodePaint)
                nodePaint.style = Paint.Style.FILL
            }
        }

        val flagOn = doneCount >= total
        val fr = 8f * sx
        flagPaint.color = if (flagOn) Color.parseColor("#D4E867") else Color.TRANSPARENT
        flagPaint.alpha = 255
        canvas.drawCircle(tx(flag[0]), ty(flag[1]), fr, flagPaint)
    }
}
