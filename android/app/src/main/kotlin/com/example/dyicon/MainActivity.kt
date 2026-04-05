package com.example.dyicon

import android.content.ComponentName
import android.content.pm.PackageManager
import android.os.Bundle
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity: FlutterActivity() {
    private val CHANNEL = "app.icon.change"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Disable MainActivity launcher icon
        val pm = packageManager
        val component = ComponentName(this, MainActivity::class.java)

        pm.setComponentEnabledSetting(
            component,
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )
    }

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL)
            .setMethodCallHandler { call, result ->

                if (call.method == "changeIcon") {
                    val iconName = call.argument<String>("icon") ?: "default"

                    changeIcon(iconName)
                    result.success("done")
                } else {
                    result.notImplemented()
                }
            }
    }

    private fun changeIcon(icon: String) {
        val pm = packageManager

        val default = ComponentName(this, "$packageName.MainActivityDefault")
        val alt = ComponentName(this, "$packageName.MainActivityAlt")

        if (icon == "default") {
            pm.setComponentEnabledSetting(
                default,
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP
            )

            pm.setComponentEnabledSetting(
                alt,
                PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                PackageManager.DONT_KILL_APP
            )

        } else {
            pm.setComponentEnabledSetting(
                default,
                PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                PackageManager.DONT_KILL_APP
            )

            pm.setComponentEnabledSetting(
                alt,
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP
            )
        }
    }
}