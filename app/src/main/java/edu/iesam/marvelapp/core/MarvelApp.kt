package edu.iesam.marvelapp.core

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MarvelApp : Application() {

    override fun onCreate() {
        super.onCreate()

    }


}