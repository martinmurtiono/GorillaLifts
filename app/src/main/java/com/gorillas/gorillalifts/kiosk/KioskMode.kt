package com.gorillas.gorillalifts.kiosk

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.BatteryManager
import android.os.Build
import android.os.UserManager
import android.provider.Settings
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

/**
 * Pins the app to the screen when it is the device owner (only the browser demo emulator sets that up).
 * In lock task mode, Home and Recents disappear, the notification shade and the power menu stop working,
 * and nothing can start an app that is not on the allowlist. The app is also made the home screen, so if
 * it ever crashes, Android starts it again and does not show the launcher. On top of that it hides the status
 * and navigation bars, keeps the screen on, and blocks the system screens and dialogs a visitor could otherwise
 * reach (safe boot, factory reset, other users, volume, calls, autofill and so on).
 */
object KioskMode {
    private const val HOME_ALIAS = "com.gorillas.gorillalifts.KioskHome"

    fun enterIfDeviceOwner(activity: Activity) {
        val dpm = activity.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        if (!dpm.isDeviceOwnerApp(activity.packageName)) return
        val admin = ComponentName(activity, KioskAdminReceiver::class.java)

        dpm.setLockTaskPackages(admin, arrayOf(activity.packageName))
        // Default lock task features: no home, recents, notifications, status bar info, power menu or keyguard.
        dpm.setLockTaskFeatures(admin, DevicePolicyManager.LOCK_TASK_FEATURE_NONE)
        dpm.setKeyguardDisabled(admin, true)
        dpm.setStatusBarDisabled(admin, true)
        for (restriction in restrictions()) dpm.addUserRestriction(admin, restriction)
        // Never let the screen turn off: the visitor would only see a black stream.
        val pluggedIn = BatteryManager.BATTERY_PLUGGED_AC or BatteryManager.BATTERY_PLUGGED_USB or BatteryManager.BATTERY_PLUGGED_WIRELESS
        dpm.setGlobalSetting(admin, Settings.Global.STAY_ON_WHILE_PLUGGED_IN, pluggedIn.toString())
        hideSystemBars(activity)

        val home = ComponentName(activity.packageName, HOME_ALIAS)
        activity.packageManager.setComponentEnabledSetting(
            home, PackageManager.COMPONENT_ENABLED_STATE_ENABLED, PackageManager.DONT_KILL_APP,
        )
        val homeFilter = IntentFilter(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            addCategory(Intent.CATEGORY_DEFAULT)
        }
        dpm.addPersistentPreferredActivity(admin, homeFilter, home)

        val am = activity.getSystemService(Context.ACTIVITY_SERVICE) as android.app.ActivityManager
        if (am.lockTaskModeState == android.app.ActivityManager.LOCK_TASK_MODE_NONE) activity.startLockTask()
    }

    /**
     * Full screen: no status bar, no navigation bar or gesture handle. A swipe from the edge shows them for a
     * moment, but in lock task mode they do nothing (the browser page has its own Back button).
     */
    fun hideSystemBarsIfDeviceOwner(activity: Activity) {
        val dpm = activity.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        if (dpm.isDeviceOwnerApp(activity.packageName)) hideSystemBars(activity)
    }

    private fun hideSystemBars(activity: Activity) {
        val controller = WindowCompat.getInsetsController(activity.window, activity.window.decorView)
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        controller.hide(WindowInsetsCompat.Type.systemBars())
    }

    private fun restrictions(): List<String> = buildList {
        add(UserManager.DISALLOW_SAFE_BOOT)
        add(UserManager.DISALLOW_FACTORY_RESET)
        add(UserManager.DISALLOW_ADD_USER)
        add(UserManager.DISALLOW_REMOVE_USER)
        add(UserManager.DISALLOW_ADJUST_VOLUME)
        add(UserManager.DISALLOW_MOUNT_PHYSICAL_MEDIA)
        add(UserManager.DISALLOW_OUTGOING_CALLS)
        add(UserManager.DISALLOW_SMS)
        add(UserManager.DISALLOW_SHARE_LOCATION)
        add(UserManager.DISALLOW_INSTALL_UNKNOWN_SOURCES)
        add(UserManager.DISALLOW_BLUETOOTH)
        add(UserManager.DISALLOW_CONFIG_WIFI)
        add(UserManager.DISALLOW_CONFIG_MOBILE_NETWORKS)
        add(UserManager.DISALLOW_MODIFY_ACCOUNTS)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            add(UserManager.DISALLOW_SYSTEM_ERROR_DIALOGS) // no "app isn't responding" or crash dialogs
            add(UserManager.DISALLOW_AUTOFILL)
            add(UserManager.DISALLOW_PRINTING)
            add(UserManager.DISALLOW_AIRPLANE_MODE)
            add(UserManager.DISALLOW_CONFIG_SCREEN_TIMEOUT)
            add(UserManager.DISALLOW_CONFIG_BRIGHTNESS)
            add(UserManager.DISALLOW_CONFIG_LOCATION)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            add(UserManager.DISALLOW_CONTENT_CAPTURE)
            add(UserManager.DISALLOW_CONTENT_SUGGESTIONS)
        }
    }
}
