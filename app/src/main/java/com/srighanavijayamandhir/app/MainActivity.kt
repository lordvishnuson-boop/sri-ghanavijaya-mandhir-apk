package com.srighanavijayamandhir.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private var summerClassRegistered = 0
    private val maxSummerSeats = 40

    private val tenMonthEvents = listOf(
        "Month 1: Guru Pooja & Abhishekam",
        "Month 2: Bhajan Sandhya",
        "Month 3: Annadanam Seva",
        "Month 4: Veda Parayanam",
        "Month 5: Summer Classes (15-day prior alert)",
        "Month 6: Karthika Deepotsavam",
        "Month 7: Sahasranama Archana",
        "Month 8: Pavitrotsavam",
        "Month 9: Harikatha Kalakshepam",
        "Month 10: Mandhir Pratishtha Vardhanti"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val container = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(40, 40, 40, 40)
        }

        val title = TextView(this).apply {
            text = "Sri Ghanavijaya Mandhir"
            textSize = 22f
        }
        val usernameInput = EditText(this).apply { hint = "Username (must end with sairam)" }
        val otpInput = EditText(this).apply { hint = "Demo OTP (123456)" }
        val passwordInput = EditText(this).apply {
            hint = "Password"
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        val idInput = EditText(this).apply { hint = "ID / Verification Reference" }

        val statusText = TextView(this).apply {
            text = "Sunday Darshanam: 7:00 AM - 6:00 PM\nSummer Seats Left: ${maxSummerSeats - summerClassRegistered}/40"
            setPadding(0, 24, 0, 24)
        }

        val loginBtn = Button(this).apply { text = "Login & Check Sunday Darshanam" }
        val registerBtn = Button(this).apply { text = "Register Summer Class (Max 40)" }

        loginBtn.setOnClickListener {
            val user = usernameInput.text.toString().trim().lowercase()
            val otp = otpInput.text.toString().trim()
            val pass = passwordInput.text.toString()

            if (!user.endsWith("sairam")) {
                statusText.text = "Username must end with 'sairam'."
                return@setOnClickListener
            }
            if (otp != "123456" || pass.length < 4) {
                statusText.text = "Enter valid demo OTP (123456) and password (4+ chars)."
                return@setOnClickListener
            }

            val isSunday = Calendar.getInstance().get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY
            val darshanMsg = if (isSunday) {
                "Today is Sunday: Darshanam open (7:00 AM - 6:00 PM)."
            } else {
                "Darshanam is only on Sundays (7:00 AM - 6:00 PM)."
            }

            statusText.text = buildString {
                appendLine("Welcome, $user")
                appendLine(darshanMsg)
                appendLine("Events:")
                tenMonthEvents.forEach { appendLine("• $it") }
            }
        }

        registerBtn.setOnClickListener {
            if (summerClassRegistered >= maxSummerSeats) {
                statusText.text = "Summer classes are full (40/40)."
            } else {
                summerClassRegistered++
                val left = maxSummerSeats - summerClassRegistered
                statusText.text = "Registered! Notification scheduled 15 days prior. Seats left: $left/40"
            }
        }

        container.addView(title)
        container.addView(usernameInput)
        container.addView(otpInput)
        container.addView(passwordInput)
        container.addView(idInput)
        container.addView(loginBtn)
        container.addView(registerBtn)
        container.addView(statusText)
        scroll.addView(container)
        setContentView(scroll)
    }
}
