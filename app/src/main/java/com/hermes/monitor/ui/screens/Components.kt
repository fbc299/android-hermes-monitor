package com.hermes.monitor.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hermes.monitor.model.GatewayStatus
import com.hermes.monitor.model.Stats
import com.hermes.monitor.model.ToolCallRank
import com.hermes.monitor.model.CronJob
import com.hermes.monitor.model.LogEntry
import com.hermes.monitor.ui.theme.*

/**
 * 网关状态卡片
 */
@Composable
fun GatewayStatusCard(gateway: GatewayStatus) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 左侧：状态 + 版本
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // 状态指示灯
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (gateway.running) SuccessGreen else ErrorRed
                            )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (gateway.running) "运行中" else "已停止",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = if (gateway.running) SuccessGreen else ErrorRed
                        )
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    if (gateway.version.isNotBlank()) {
                        Text(
                            text = "v${gateway.version}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                    if (gateway.uptime.isNotBlank()) {
                        Text(
                            text = "运行 ${gateway.uptime}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }

            // 右侧：大图标
            Icon(
                imageVector = if (gateway.running) Icons.Default.CloudDone
                    else Icons.Default.CloudOff,
                contentDescription = null,
                tint = if (gateway.running) SuccessGreen else ErrorRed,
                modifier = Modifier.size(56.dp)
            )
        }
    }
}

/**
 * 统计概览卡片 - 三个数字并排
 */
@Composable
fun StatsOverviewCard(stats: Stats, lastUpdated: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "实时统计",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
                if (lastUpdated.isNotBlank()) {
                    Text(
                        text = lastUpdated,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(
                    icon = Icons.Default.People,
                    label = "活跃会话",
                    value = stats.activeSessions.toString(),
                    color = Purple80
                )
                StatItem(
                    icon = Icons.Default.Adb,
                    label = "API 调用",
                    value = formatNumber(stats.apiCalls),
                    color = AccentAmber
                )
                StatItem(
                    icon = Icons.Default.Message,
                    label = "消息数",
                    value = formatNumber(stats.messageCount),
                    color = Pink80
                )
            }
        }
    }
}

@Composable
fun StatItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.weight(1f)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = color
            )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}

/**
 * 工具调用排行行
 */
@Composable
fun ToolCallRow(rank: ToolCallRank, index: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 排名
            Text(
                text = "#$index",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (index <= 3) AccentAmber else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.width(36.dp)
            )

            // 工具名
            Text(
                text = rank.toolName,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            // 调用次数
            Text(
                text = "${rank.callCount} 次",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Purple80
                )
            )
        }
    }
}

/**
 * 定时任务列表
 */
@Composable
fun CronJobsList(jobs: List<CronJob>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        jobs.forEach { job ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (job.enabled)
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f)
                    else
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = job.name,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.Medium
                            )
                        )
                        Text(
                            text = job.cronExpression,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                            )
                        )
                        Text(
                            text = "下次运行: ${job.nextRun}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = if (job.enabled) SuccessGreen else MaterialTheme.colorScheme.error
                            )
                        )
                    }

                    // 开关
                    Switch(
                        checked = job.enabled,
                        onCheckedChange = { /* TODO: toggle */ },
                        enabled = false // 只读展示
                    )
                }
            }
        }
    }
}

/**
 * 日志列表
 */
@Composable
fun LogsList(logs: List<LogEntry>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0D0D0D)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            logs.forEach { log ->
                LogRow(log)
            }
        }
    }
}

@Composable
fun LogRow(log: LogEntry) {
    val levelColor = when (log.level.uppercase()) {
        "ERROR", "FATAL" -> Color(0xFFEF5350)
        "WARN" -> Color(0xFFFFB74D)
        "INFO" -> Color(0xFF81C784)
        "DEBUG" -> Color(0xFF64B5F6)
        else -> Color(0xFFAAAAAA)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 时间戳
        Text(
            text = log.timestamp,
            style = MaterialTheme.typography.bodySmall.copy(
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                color = Color(0xFF666666)
            ),
            modifier = Modifier.widthIn(min = 72.dp)
        )

        // 级别标签
        Text(
            text = "[${log.level}]",
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Bold,
                color = levelColor,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
            ),
            modifier = Modifier.widthIn(min = 48.dp)
        )

            // 消息
            Text(
                text = log.message,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                    color = Color(0xFFCCCCCC)
                ),
                modifier = Modifier.weight(1f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
    }
}

/**
 * 数字格式化
 */
fun formatNumber(num: Int): String {
    return when {
        num >= 1_000_000 -> String.format("%.1fM", num / 1_000_000.0)
        num >= 1_000 -> String.format("%.1fK", num / 1_000.0)
        else -> num.toString()
    }
}
