package com.atta.expensetracker.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.atta.expensetracker.ui.theme.*
import kotlin.math.*

@Composable
fun MonthlyChart(
    categoryBreakdown: Map<String, Double>
) {
    if (categoryBreakdown.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No expenses this month",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val colors = listOf(Green, Blue, Orange, Purple, Teal, Indigo, Red)
    val total = categoryBreakdown.values.sum()
    
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Pie chart
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier.size(150.dp)
            ) {
                drawPieChart(categoryBreakdown, colors, total)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Legend
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categoryBreakdown.entries.forEachIndexed { index, (category, amount) ->
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .background(
                                    colors[index % colors.size],
                                    CircleShape
                                )
                        )
                        Text(
                            text = category,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "£${String.format("%.2f", amount)}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawPieChart(
    data: Map<String, Double>,
    colors: List<Color>,
    total: Double
) {
    val center = Offset(size.width / 2f, size.height / 2f)
    val radius = minOf(size.width, size.height) / 2f - 20f
    var startAngle = -90f
    
    data.entries.forEachIndexed { index, (_, value) ->
        val sweepAngle = (value / total) * 360f
        val color = colors[index % colors.size]
        
        drawArc(
            color = color,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = true,
            topLeft = Offset(center.x - radius, center.y - radius),
            size = Size(radius * 2, radius * 2)
        )
        
        startAngle += sweepAngle
    }
}