package com.personal.applock

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import com.personal.applock.databinding.ActivityMainBinding
import java.util.UUID

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val appCheckBoxes = mutableMapOf<String, CheckBox>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSecretSection()
        setupDurationSection()
        loadAppList()

        binding.saveButton.setOnClickListener { saveLockedApps() }
        binding.accessibilityButton.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
    }

    override fun onResume() {
        super.onResume()
        // Reflect latest checked state in case locked apps changed elsewhere
        val locked = Prefs.getLockedApps(this)
        appCheckBoxes.forEach { (pkg, cb) -> cb.isChecked = pkg in locked }
    }

    private fun setupSecretSection() {
        val existing = Prefs.getSecret(this)
        binding.secretInput.setText(existing ?: "")
        renderQr(existing)

        binding.generateSecretButton.setOnClickListener {
            val typed = binding.secretInput.text.toString().trim()
            val value = typed.ifEmpty { UUID.randomUUID().toString() }
            if (typed.isEmpty()) binding.secretInput.setText(value)
            Prefs.setSecret(this, value)
            renderQr(value)
            Toast.makeText(
                this,
                "Secret saved. Screenshot the QR below and stick it in your book.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun renderQr(value: String?) {
        if (value.isNullOrEmpty()) {
            binding.qrImage.setImageDrawable(null)
            return
        }
        try {
            val size = 600
            val writer = QRCodeWriter()
            val matrix = writer.encode(value, BarcodeFormat.QR_CODE, size, size)
            val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
            for (x in 0 until size) {
                for (y in 0 until size) {
                    bmp.setPixel(x, y, if (matrix.get(x, y)) Color.BLACK else Color.WHITE)
                }
            }
            binding.qrImage.setImageBitmap(bmp)
        } catch (e: Exception) {
            Log.e("MainActivity", "QR render failed", e)
        }
    }

    private fun setupDurationSection() {
        binding.durationInput.setText(Prefs.getDurationMinutes(this).toString())
        binding.saveDurationButton.setOnClickListener {
            val minutes = binding.durationInput.text.toString().toIntOrNull() ?: 7
            val clamped = minutes.coerceIn(1, 60)
            Prefs.setDurationMinutes(this, clamped)
            Toast.makeText(this, "Unlock duration set to $clamped min", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadAppList() {
        binding.appListContainer.removeAllViews()
        appCheckBoxes.clear()
        val pm = packageManager
        val lockedApps = Prefs.getLockedApps(this)
        val launcherIntent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        val resolved = pm.queryIntentActivities(launcherIntent, 0)
            .distinctBy { it.activityInfo.packageName }
            .filter { it.activityInfo.packageName != packageName }
            .sortedBy { it.loadLabel(pm).toString().lowercase() }

        for (info in resolved) {
            val pkg = info.activityInfo.packageName
            val label = info.loadLabel(pm).toString()
            val cb = CheckBox(this).apply {
                text = label
                isChecked = pkg in lockedApps
            }
            appCheckBoxes[pkg] = cb
            binding.appListContainer.addView(cb)
        }
    }

    private fun saveLockedApps() {
        val selected = appCheckBoxes.filterValues { it.isChecked }.keys
        Prefs.setLockedApps(this, selected)
        Toast.makeText(this, "Saved ${selected.size} locked app(s)", Toast.LENGTH_SHORT).show()
    }
}
