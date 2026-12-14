package lt.luckyshot.aim

import android.app.Service
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.View
import android.view.WindowManager

class OverlayService : Service() {
    private lateinit var windowManager: WindowManager
    private var aimView: AimView? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (aimView != null) return START_STICKY
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        aimView = AimView()
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.START }
        windowManager.addView(aimView, params)
        return START_STICKY
    }

    override fun onDestroy() {
        aimView?.let { windowManager.removeView(it) }
        aimView = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private inner class AimView : View(this@OverlayService) {
        private val ray = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(210, 0, 235, 255)
            strokeWidth = 3.5f
            style = Paint.Style.STROKE
        }
        private val marker = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(230, 255, 220, 0)
            strokeWidth = 2.5f
            style = Paint.Style.STROKE
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val w = width.toFloat()
            val h = height.toFloat()
            val startX = w * 0.5f
            val startY = h * 0.68f
            val targets = arrayOf(
                0.08f to 0.20f, 0.50f to 0.16f, 0.92f to 0.20f,
                0.08f to 0.80f, 0.50f to 0.84f, 0.92f to 0.80f
            )
            targets.forEach { point ->
                val x = w * point.first
                val y = h * point.second
                canvas.drawLine(startX, startY, x, y, ray)
                canvas.drawCircle(x, y, 13f, marker)
            }
            canvas.drawCircle(startX, startY, 18f, marker)
        }
    }
}
