package com.gorillas.gorillalifts.kiosk

import android.app.admin.DeviceAdminReceiver

/**
 * Lets the demo emulator make this app its device owner:
 *   adb shell dpm set-device-owner com.gorillas.gorillalifts/.kiosk.KioskAdminReceiver
 * Nothing happens on a normal phone, where the app is never device owner.
 */
class KioskAdminReceiver : DeviceAdminReceiver()
