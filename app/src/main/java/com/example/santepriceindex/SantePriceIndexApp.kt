package com.example.santepriceindex

import android.app.Application
import com.google.firebase.FirebaseApp

class SantePriceIndexApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
