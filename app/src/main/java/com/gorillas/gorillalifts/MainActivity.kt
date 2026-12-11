package com.gorillas.gorillalifts

import android.app.Activity
import android.content.Context
import android.graphics.Rect
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.View.OnTouchListener
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.gorillas.gorillalifts.kiosk.KioskMode
import com.gorillas.gorillalifts.ui.exerciselogger.ExerciseLoggerViewModel
import com.gorillas.gorillalifts.ui.settings.SettingsFragment


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize the settings
        initSettings()

        val exerciseLoggerViewModel =
            ViewModelProvider(this).get(ExerciseLoggerViewModel::class.java)
        val num = exerciseLoggerViewModel.count
        val navView: BottomNavigationView = findViewById(R.id.nav_view)
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_exerciselogger, R.id.navigation_calculator, R.id.navigation_exercises, R.id.navigation_settings
            )
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
        navView.setOnItemSelectedListener { item ->
            NavigationUI.onNavDestinationSelected(item, navController)
            return@setOnItemSelectedListener true
        }
    }

    override fun onResume() {
        super.onResume()
        // Browser demo only: pins the app to the screen when the emulator made it device owner.
        KioskMode.enterIfDeviceOwner(this)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        // Dialogs and the keyboard can bring the system bars back: hide them again.
        if (hasFocus) KioskMode.hideSystemBarsIfDeviceOwner(this)
    }

    // Provides return arrow function
    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }

    // Close keyboard after changing focus/clicking elsewhere
    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            val view = currentFocus
            if (view is EditText) {
                val outRect = Rect()
                view.getGlobalVisibleRect(outRect)
                if (!outRect.contains(event.rawX.toInt(), event.rawY.toInt())) {
                    view.clearFocus()
                    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(view.windowToken, 0)
                }
            }
        }
        return super.dispatchTouchEvent(event)
    }

    private fun initSettings() {
        val sharedPref = getPreferences(Context.MODE_PRIVATE) ?: return

        val weightUnit = sharedPref.getString("weightUnit", getString(R.string.lbs)).toString()
        val has55 = sharedPref.getBoolean("has55", false)
        val has45 = sharedPref.getBoolean("has45", true)
        val has35 = sharedPref.getBoolean("has35", true)
        val has25 = sharedPref.getBoolean("has25", true)
        val has10 = sharedPref.getBoolean("has10", true)
        val has5 = sharedPref.getBoolean("has5", true)
        val has2p5 = sharedPref.getBoolean("has2p5", true)

        val sharedViewModel = ViewModelProvider(this)[SharedViewModel::class.java]
        sharedViewModel.weightUnit = weightUnit
        sharedViewModel.has55 = has55
        sharedViewModel.has45 = has45
        sharedViewModel.has35 = has35
        sharedViewModel.has25 = has25
        sharedViewModel.has10 = has10
        sharedViewModel.has5 = has5
        sharedViewModel.has2p5 = has2p5
    }
}