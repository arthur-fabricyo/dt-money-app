package com.elfabrica.dtmoney

import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardDataTest {
    @Test fun groupsAllExpensesByCategoryAndKeepsIncomeSeparate() {
        fun row(id: Long, type: Int, cents: Long, category: String) = Transaction(
            id, TransactionInput(category, cents, if (category == "Mercado") 1 else 2, type), category, "2026-11-15T12:00:00Z"
        )
        val data = dashboardData(listOf(row(1, Direction.EXPENSE.typeId, 200, "Mercado"),
            row(2, Direction.EXPENSE.typeId, 300, "Mercado"),
            row(3, Direction.INCOME.typeId, 1000, "Salário")))
        assertEquals(1000L, data.income)
        assertEquals(500L, data.expense)
        assertEquals(listOf("Mercado" to 500L), data.categories.map { it.name to it.cents })
    }
    @Test fun countsKnownCategoryOriginsAndKeepsUnknownSeparate() {
        fun row(id: Long, source: CategorySource?) = Transaction(
            id, TransactionInput("Teste", 100, 1, Direction.EXPENSE.typeId), "Teste",
            "2026-11-15T12:00:00Z", categorySource = source
        )
        val data = dashboardData(listOf(row(1, CategorySource.MODEL), row(2, CategorySource.MANUAL),
            row(3, CategorySource.UNSET), row(4, null)))
        assertEquals(1, data.aiCategories)
        assertEquals(1, data.manualCategories)
        assertEquals(2, data.unknownCategories)
    }
}
