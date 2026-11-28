package com.elfabrica.dtmoney

import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultFiltersTest {
    @Test fun defaultPeriodIncludesTodayAndPrevious29Days() {
        val zone = ZoneId.of("America/Sao_Paulo")
        val filters = defaultFilters(LocalDate.of(2026, 11, 28), zone)
        assertEquals("2026-10-30T03:00:00Z", filters.from)
        assertEquals("2026-11-29T02:59:59.999Z", filters.to)
    }
}
