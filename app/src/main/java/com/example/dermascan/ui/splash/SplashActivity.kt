package com.example.dermascan.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.dermascan.R
import com.example.dermascan.databinding.ActivitySplashBinding
import com.example.dermascan.ui.home.MainActivity

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Simple scale and fade animation for logo and circle
        val pulseAnim = AnimationUtils.loadAnimation(this, R.anim.pulse)
        binding.glowingCircle.startAnimation(pulseAnim)
        binding.appLogo.startAnimation(pulseAnim)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 2500)
    }
}
