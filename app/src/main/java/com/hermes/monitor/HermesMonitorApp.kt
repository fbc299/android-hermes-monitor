package com.hermes.monitor

import android.app.Application
import com.hermes.monitor.api.RetrofitClient

class HermesMonitorApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // 初始化全局单例
        RetrofitClient
    }
}
