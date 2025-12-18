package com.example.agm.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("agm-offline-checkin", "engine ready=$ok ($message)") }
    }
}
