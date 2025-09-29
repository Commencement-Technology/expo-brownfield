package com.dawidmatyjasikswm.expobrownfield

import android.content.Intent
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

class ActivitySwitcherModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {

    override fun getName(): String {
        return "ActivitySwitcher"
    }

    @ReactMethod
    fun switchToNativeActivity() {
        val activity = reactApplicationContext.currentActivity
        activity?.let {
            val intent = Intent(it, NativeActivity::class.java)
            it.startActivity(intent)
            it.finish()
        }
    }
}
