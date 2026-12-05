package com.edaakyil.app.flags

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FlagsApplication : Application() {
    // The variable is initialized during the call to onCreate(), so the variable needs to be marked
    // with the lateinit modifier.
    lateinit var container: IAppContainer // connect the application object to the application container

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}