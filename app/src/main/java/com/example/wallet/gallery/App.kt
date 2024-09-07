package com.example.wallet.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("wallet-user-faces", "engine ready=$ok ($message)") }
    }
}
