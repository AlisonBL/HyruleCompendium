package com.example.hyrulecompendium

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hyrulecompendium.ui.fragments.LoginFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            v.setPadding(systemBars.left, systemBars.top,
                systemBars.right, systemBars.bottom)
            insets
        }

        supportFragmentManager.addOnBackStackChangedListener {
            updateSystemBars()
        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LoginFragment())
                .commit()
        }

        updateSystemBars()
    }

    private fun updateSystemBars() {
        val fragment = supportFragmentManager.findFragmentById(
            R.id.fragment_container
        )
        val isLogin = fragment == null || fragment is LoginFragment
        val color = if (isLogin) R.color.hyrule_night_top
        else R.color.parchment_bg

        findViewById<View>(R.id.main).setBackgroundColor(
            ContextCompat.getColor(this, color)
        )

        val controller = WindowCompat.getInsetsController(
            window, window.decorView
        )
        controller.isAppearanceLightStatusBars = !isLogin
        controller.isAppearanceLightNavigationBars = !isLogin
    }
}

