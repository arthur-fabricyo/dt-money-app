package com.elfabrica.dtmoney

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun DashboardCharts(data: DashboardData, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        DtCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Origem da categoria", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Quantidade de transações. Origem registrada neste aparelho.",
                    color = DtColors.Muted, style = MaterialTheme.typography.bodySmall)
                val max = maxOf(data.aiCategories, data.manualCategories, data.unknownCategories, 1)
                CountBar("IA", data.aiCategories, max, DtColors.Green)
                CountBar("Manual", data.manualCategories, max, Color(0xFF6C9EF8))
                CountBar("Não registrada", data.unknownCategories, max, DtColors.Muted)
            }
        }
        DtCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Entradas e saídas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                val max = maxOf(data.income, data.expense, 1L)
                ChartBar("Entradas", data.income, max, DtColors.Green)
                ChartBar("Saídas", data.expense, max, DtColors.Red)
            }
        }
        DtCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Gastos por categoria", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                if (data.categories.isEmpty()) {
                    Text("Nenhuma saída no período selecionado.", color = DtColors.Muted)
                } else {
                    val max = data.categories.first().cents.coerceAtLeast(1)
                    data.categories.forEach { category ->
                        val color = runCatching { Color(android.graphics.Color.parseColor(category.color)) }.getOrDefault(DtColors.Green)
                        ChartBar(category.name, category.cents, max, color)
                    }
                }
            }
        }
    }
}

@Composable
private fun CountBar(label: String, value: Int, max: Int, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text(value.toString(), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
        }
        Box(Modifier.fillMaxWidth().height(10.dp).background(DtColors.Border, RoundedCornerShape(5.dp))) {
            if (value > 0) Box(Modifier.fillMaxWidth(value.toFloat() / max)
                .height(10.dp).background(color, RoundedCornerShape(5.dp)))
        }
    }
}

@Composable
private fun ChartBar(label: String, value: Long, max: Long, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            Text(money(value), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
        }
        Box(Modifier.fillMaxWidth().height(10.dp).background(DtColors.Border, RoundedCornerShape(5.dp))) {
            if (value > 0) Box(Modifier.fillMaxWidth((value.toDouble() / max).toFloat().coerceIn(0f, 1f))
                .height(10.dp).background(color, RoundedCornerShape(5.dp)))
        }
    }
}
