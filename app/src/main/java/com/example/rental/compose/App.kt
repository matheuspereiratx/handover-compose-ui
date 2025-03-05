package com.example.rental.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("handover-compose-ui", "engine ready=$ok ($message)") }
    }
}
