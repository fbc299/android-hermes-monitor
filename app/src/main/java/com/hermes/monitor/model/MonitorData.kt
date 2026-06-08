package com.hermes.monitor.model

/**
 * 网关状态
 */
data class GatewayStatus(
    val running: Boolean = false,
    val uptime: String = "",
    val version: String = ""
)

/**
 * 统计数据
 */
data class Stats(
    val activeSessions: Int = 0,
    val apiCalls: Int = 0,
    val messageCount: Int = 0
)

/**
 * 工具调用排行
 */
data class ToolCallRank(
    val toolName: String = "",
    val callCount: Int = 0,
    val avgDurationMs: Long = 0
)

/**
 * 定时任务
 */
data class CronJob(
    val name: String = "",
    val cronExpression: String = "",
    val nextRun: String = "",
    val enabled: Boolean = true
)

/**
 * 日志条目
 */
data class LogEntry(
    val timestamp: String = "",
    val level: String = "",
    val message: String = ""
)

/**
 * 完整的 API 响应数据
 */
data class MonitorData(
    val gateway: GatewayStatus = GatewayStatus(),
    val stats: Stats = Stats(),
    val toolCalls: List<ToolCallRank> = emptyList(),
    val cronJobs: List<CronJob> = emptyList(),
    val logs: List<LogEntry> = emptyList(),
    val lastUpdated: String = ""
)

/**
 * 错误状态
 */
sealed class DataState {
    object Loading : DataState()
    data class Success(val data: MonitorData) : DataState()
    data class Error(val message: String) : DataState()
}
