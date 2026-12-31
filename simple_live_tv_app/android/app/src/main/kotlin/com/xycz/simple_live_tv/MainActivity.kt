package com.xycz.simple_live_tv

import io.flutter.embedding.android.FlutterActivity

class MainActivity: FlutterActivity() {
    override fun configureFlutterEngine(flutterEngine: io.flutter.embedding.engine.FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        com.xycz.update.registerAppUpdate(this, flutterEngine)
    }
}
