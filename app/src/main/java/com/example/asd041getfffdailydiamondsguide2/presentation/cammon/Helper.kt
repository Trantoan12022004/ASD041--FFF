package com.example.asd041getfffdailydiamondsguide2.presentation.cammon

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.res.ResourcesCompat
import com.example.asd041getfffdailydiamondsguide2.R

object Helper {
    /**
     * Hiển thị thông báo chúc mừng tùy chỉnh
     * @param context Context từ Activity hoặc Fragment
     */
    fun showCongratulationToast(context: Context) {
        val textView = TextView(context).apply {
            text = "Congratulation"
            setTextColor(Color.BLACK)
            // Sử dụng frame mặc định của Android
            setBackgroundResource(android.R.drawable.toast_frame)
            // Màu nền trắng xanh nhạt theo thiết kế
            backgroundTintList = ColorStateList.valueOf(Color.parseColor("#F1FFF1"))
            setPadding(60, 20, 60, 20)
            typeface = ResourcesCompat.getFont(context, R.font.outfit_medium)
            textSize = 16f
            gravity = Gravity.CENTER
        }

        Toast(context).apply {
            duration = Toast.LENGTH_SHORT
            view = textView
            // Hiển thị ở giữa màn hình
            setGravity(Gravity.BOTTOM, 0, 100)
            show()
        }
    }
}