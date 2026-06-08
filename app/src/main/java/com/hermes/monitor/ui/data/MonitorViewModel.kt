package com.hermes.monitor.ui.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hermes.monitor.api.RetrofitClient
import com.hermes.monitor.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class MonitorViewModel : ViewModel() {

    var dataState by mutableStateOf<DataState>(DataState.Loading)
        private set

    var lastRefreshTime by mutableStateOf<String>("")
        private set

    private val dateFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    init {
        fetchData()
    }

    private fun refreshTimer() {
        viewModelScope.launch {
            while (true) {
                delay(10_000L)
                fetchData()
            }
        }
    }

    fun refresh() {
        fetchData()
    }

    private fun fetchData() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getStatus()
                if (response.isSuccessful && response.body() != null) {
                    val monitorData = response.body()!!
                    // 补充最后更新时间
                    val dataWithTime = monitorData.copy(
                        lastUpdated = dateFormat.format(System.currentTimeMillis())
                    )
                    dataState = DataState.Success(dataWithTime)
                    lastRefreshTime = dataWithTime.lastUpdated
                } else {
                    dataState = DataState.Error(
                        "请求失败: ${response.code()} ${response.message()}"
                    )
                }
            } catch (e: Exception) {
                dataState = DataState.Error(
                    "连接失败: ${e.message ?: "未知错误"}"
                )
            }
        }
    }
}
