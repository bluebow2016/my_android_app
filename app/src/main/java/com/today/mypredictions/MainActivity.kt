package com.today.mypredictions

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_football -> loadFragment(FootballTipsFragment())
                R.id.nav_basketball -> loadFragment(BasketballTipsFragment())
                R.id.nav_premium_vip -> loadFragment(PremiumVipTipsFragment())
                R.id.nav_premium_free -> loadFragment(PremiumFreeVipFragment())
                R.id.nav_history -> loadFragment(HistoryFragment())
                else -> false
            }
        }

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(FootballTipsFragment())
        }

        // Hamburger menu setup
        val drawerLayout = findViewById<DrawerLayout>(R.id.drawer_layout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)

        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(navigationView)
        }

        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_suggestions -> showMessage("Suggestions/Requests clicked!")
                R.id.nav_upgrade -> showMessage("Upgrade to Premium clicked!")
                R.id.nav_terms -> showMessage("Terms of Service clicked!")
                R.id.nav_privacy -> showMessage("Privacy Policy clicked!")
                R.id.nav_support -> showMessage("Chat/Support clicked!")
                R.id.nav_profile -> showMessage("Profile clicked!")
                R.id.nav_logout -> showMessage("Logout clicked!")
            }
            drawerLayout.closeDrawer(navigationView)
            true
        }
    }

    private fun loadFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
        return true
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}