package com.atta.myapp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.ui.vm.CategoryViewModel
import com.atta.myapp.ui.vm.ExpenseViewModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate

@Composable
fun CategoryBreakdownChart() {
    val expenseVm: ExpenseViewModel = hiltViewModel()
    val categoryVm: CategoryViewModel = hiltViewModel()
    val totals = expenseVm.categoryTotals.collectAsState()
    val categories = categoryVm.categories.collectAsState()

    AndroidView(
        factory = { context ->
            PieChart(context).apply {
                description.isEnabled = false
                legend.isEnabled = false
            }
        },
        modifier = Modifier.fillMaxWidth(),
        update = { pieChart ->
            val idToName = categories.value.associate { it.id to it.name }
            val entries = totals.value.map { ct ->
                val label = idToName[ct.categoryId] ?: "Uncategorized"
                PieEntry(ct.total.toFloat(), label)
            }
            val dataSet = PieDataSet(entries, "").apply {
                colors = ColorTemplate.MATERIAL_COLORS.asList()
                sliceSpace = 2f
            }
            pieChart.data = PieData(dataSet)
            pieChart.invalidate()
        }
    )
}
