package com.rahat.chargealarm

import android.Manifest
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.rahat.chargealarm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences("charge_alarm_prefs", MODE_PRIVATE)

        val savedThreshold = prefs.getInt("threshold", 90)
        binding.thresholdSlider.value = savedThreshold.toFloat()
        binding.thresholdLabel.text = getString(R.string.threshold_label, savedThreshold)

        binding.thresholdSlider.addOnChangeListener { _, value, _ ->
            binding.thresholdLabel.text = getString(R.string.threshold_label, value.toInt())
        }

        binding.startButton.setOnClickListener {
            val threshold = binding.thresholdSlider.value.toInt()
            prefs.edit().putInt("threshold", threshold).apply()
            requestNotificationPermissionIfNeeded()
            val serviceIntent = Intent(this, BatteryMonitorService::class.java)
            ContextCompat.startForegroundService(this, serviceIntent)
            binding.statusLabel.text = getString(R.string.status_running, threshold)
        }

        binding.stopButton.setOnClickListener {
            stopService(Intent(this, BatteryMonitorService::class.java))
            binding.statusLabel.text = getString(R.string.status_stopped)
        }
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001
                )
            }
        }
    }
}
