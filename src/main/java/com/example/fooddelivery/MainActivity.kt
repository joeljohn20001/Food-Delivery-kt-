package com.example.fooddelivery

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var navigationView: NavigationView
    private lateinit var searchView: SearchView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Initialize DrawerLayout and NavigationView
        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.navigationView)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Initialize Bottom Navigation
        bottomNav = findViewById(R.id.bottomNavigationView)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment(), "HomeFragment")
                R.id.nav_menu -> loadFragment(MenuFragment(), "MenuFragment")
                R.id.nav_cart -> loadFragment(CartFragment(), "CartFragment")
                R.id.nav_profile -> loadFragment(ProfileFragment(), "ProfileFragment")
                R.id.nav_settings -> loadFragment(SettingsFragment(), "SettingsFragment")
            }
            true
        }

        // Load default fragment if activity is first created
        if (savedInstanceState == null) {
            loadFragment(HomeFragment(), "HomeFragment")
        }

        // Handle Navigation Drawer Clicks
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_whatsapp -> openApp("com.example.lab31")  // Replace with actual package name
                R.id.nav_instagram -> openApp("com.example.calculator1")
                R.id.nav_facebook -> openApp("com.example.cia")
                R.id.nav_twitter -> openApp("com.example.lab31")
                R.id.nav_youtube -> openApp("com.google.android.youtube")
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }

    /**
     * Loads the selected fragment into the container
     */
    private fun loadFragment(fragment: Fragment, tag: String) {
        val currentFragment = supportFragmentManager.findFragmentByTag(tag)
        if (currentFragment == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment, tag)
                .commitNowAllowingStateLoss()
        }
    }

    /**
     * Opens the app with the given package name if installed
     */
    private fun openApp(packageName: String) {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
        if (intent != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "App not installed: $packageName", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Inflate menu items into the App Bar
     */
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.app_bar_menu, menu)

        // Set up SearchView
        val searchItem = menu.findItem(R.id.menu_search)
        searchView = searchItem.actionView as SearchView
        searchView.queryHint = "Search for pages..."

        // Handle search input
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (query != null) {
                    when (query.lowercase()) {
                        "home" -> loadFragment(HomeFragment(), "HomeFragment")
                        "menu" -> loadFragment(MenuFragment(), "MenuFragment")
                        "cart" -> loadFragment(CartFragment(), "CartFragment")
                        "profile" -> loadFragment(ProfileFragment(), "ProfileFragment")
                        "settings" -> loadFragment(SettingsFragment(), "SettingsFragment")
                        else -> Toast.makeText(this@MainActivity, "Page not found", Toast.LENGTH_SHORT).show()
                    }
                    searchView.clearFocus() // Close keyboard after searching
                }
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return false
            }
        })

        return true
    }

    /**
     * Handle menu item selections
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_logout -> {
                Toast.makeText(this, "Logged Out!", Toast.LENGTH_SHORT).show()
                finish() // Close the app on logout
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
