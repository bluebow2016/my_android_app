package com.today.mypredictions

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Free Tips
        findViewById<Button>(R.id.btnFreeTips).setOnClickListener {
            startActivity(Intent(this, FreeTipsActivity::class.java))
        }

        // Premium Tips
        findViewById<Button>(R.id.btnPremiumTips).setOnClickListener {
            startActivity(Intent(this, PremiumTipsActivity::class.java))
        }

        // Freemium Top Tips
        findViewById<Button>(R.id.btnFreemiumTopTips).setOnClickListener {
            startActivity(Intent(this, FreemiumTopTipsActivity::class.java))
        }

        // About Us
        findViewById<Button>(R.id.btnAboutUs).setOnClickListener {
            startActivity(Intent(this, AboutUsActivity::class.java))
        }

        // Contact
        findViewById<Button>(R.id.btnContact).setOnClickListener {
            startActivity(Intent(this, ContactActivity::class.java))
        }
    }
}
