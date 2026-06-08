package com.hermes.monitor.api

import com.hermes.monitor.model.*
import retrofit2.Response
import retrofit2.http.GET

interface MonitorApiService {

    @GET("api/status")
    suspend fun getStatus(): Response<MonitorData>

    @GET("api/logs")
    suspend fun getLogs(): Response<List<LogEntry>>
}
