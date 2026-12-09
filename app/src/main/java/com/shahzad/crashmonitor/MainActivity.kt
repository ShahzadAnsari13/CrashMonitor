package com.shahzad.crashmonitor

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.shahzad.crashmonitor.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val crashlytics by lazy {
        FirebaseCrashlytics.getInstance()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupWindowInsets()
        setupCrashlytics()
        setupClickListeners()
    }
    private fun setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    private fun setupCrashlytics() {
        crashlytics.setCustomKey("screen_name", "MainActivity")
        crashlytics.setCustomKey("app_name", "CrashMonitor")
        crashlytics.log("CrashMonitor main screen opened")
    }

    private fun setupClickListeners() {

        binding.btnFatalCrash.setOnClickListener {
            generateFatalCrash()
        }

        binding.btnNonFatalException.setOnClickListener {
            generateNonFatalException()
        }
    }

    private fun generateFatalCrash() {

        addCrashContext(
            crashType = "fatal",
            triggerAction = "generate_fatal_crash"
        )

        crashlytics.log("User triggered a fatal NullPointerException")

        // Intentionally uncaught exception.
        // The application will terminate.
        throw NullPointerException(
            "Intentional fatal crash for Crashlytics testing"
        )
    }

    private fun generateNonFatalException() {

        addCrashContext(
            crashType = "non_fatal",
            triggerAction = "generate_non_fatal_exception"
        )

        crashlytics.log("User triggered a non-fatal NullPointerException")

        try {

            throw NullPointerException(
                "Intentional non-fatal exception for Crashlytics testing"
            )

        } catch (exception: NullPointerException) {

            android.util.Log.d(
                "CrashMonitor",
                "Non-fatal exception caught",
                exception
            )

            crashlytics.recordException(exception)

            android.util.Log.d(
                "CrashMonitor",
                "recordException completed"
            )

            showSuccessStatus()
        }
    }

    private fun addCrashContext(
        crashType: String,
        triggerAction: String
    ) {
        crashlytics.setCustomKey("crash_type", crashType)
        crashlytics.setCustomKey("trigger_action", triggerAction)
        crashlytics.setCustomKey("exception_type", "NullPointerException")
        crashlytics.setCustomKey("trigger_timestamp", getCurrentTimestamp())
    }

    private fun showSuccessStatus() {

        binding.cardStatus.visibility = View.VISIBLE

        binding.tvStatusTitle.text = "Non-Fatal Exception Logged"

        binding.tvStatusMessage.text =
            "Last logged: ${getCurrentTimestamp()}"
    }

    private fun getCurrentTimestamp(): String {
        return SimpleDateFormat(
            "dd MMM yyyy, hh:mm:ss a",
            Locale.getDefault()
        ).format(Date())
    }
}