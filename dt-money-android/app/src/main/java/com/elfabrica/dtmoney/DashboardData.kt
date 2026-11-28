package com.elfabrica.dtmoney

internal data class CategoryTotal(val name: String, val color: String, val cents: Long)
internal data class DashboardData(
    val income: Long = 0, val expense: Long = 0, val categories: List<CategoryTotal> = emptyList(),
    val aiCategories: Int = 0, val manualCategories: Int = 0, val unknownCategories: Int = 0
)

internal fun dashboardData(rows: List<Transaction>): DashboardData {
    val expenses = rows.filter { it.input.typeId == Direction.EXPENSE.typeId }
    return DashboardData(
        income = rows.filter { it.input.typeId == Direction.INCOME.typeId }.sumOf { it.input.cents },
        expense = expenses.sumOf { it.input.cents },
        categories = expenses.groupBy { it.input.categoryId }.values.map { group ->
            CategoryTotal(group.first().category, group.first().categoryColor, group.sumOf { it.input.cents })
        }.sortedByDescending { it.cents },
        aiCategories = rows.count { it.categorySource == CategorySource.MODEL },
        manualCategories = rows.count { it.categorySource == CategorySource.MANUAL },
        unknownCategories = rows.count { it.categorySource == null || it.categorySource == CategorySource.UNSET }
    )
}
