package com.classmanagement.backend.service.billing;

import com.classmanagement.backend.dto.billing.AdminFinancialStatsResponse;
import java.sql.Date;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class AdminFinancialStatsTest {
    @Test
    void aggregatesMonthlyInvoicesAndCurrentVipAccountsWithoutPerAccountReads() throws Exception {
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        YearMonth currentMonth = YearMonth.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        YearMonth fromMonth = currentMonth.minusMonths(2);
        YearMonth activityMonth = fromMonth.plusMonths(1);

        doAnswer(invocation -> {
            RowMapper<?> mapper = invocation.getArgument(1);
            ResultSet row = mock(ResultSet.class);
            when(row.getLong("active_vip_accounts")).thenReturn(3L);
            return mapper.mapRow(row, 0);
        }).when(jdbc).queryForObject(anyString(), any(RowMapper.class));

        doAnswer(invocation -> {
            RowCallbackHandler handler = invocation.getArgument(1);
            ResultSet row = mock(ResultSet.class);
            when(row.getDate("billing_month"))
                    .thenReturn(Date.valueOf(activityMonth.atDay(1)));
            when(row.getLong("vip_revenue_vnd")).thenReturn(250_000L);
            when(row.getLong("vip_invoice_count")).thenReturn(2L);
            when(row.getLong("vip_buyer_count")).thenReturn(1L);
            when(row.getLong("points_revenue_vnd")).thenReturn(500_000L);
            when(row.getLong("points_invoice_count")).thenReturn(1L);
            handler.processRow(row);
            return null;
        }).when(jdbc).query(anyString(), any(RowCallbackHandler.class), any(Object[].class));

        AdminFinancialStatsResponse response = service(jdbc).adminFinancialStats(
                fromMonth.toString(), currentMonth.toString());

        assertEquals(3L, response.activeVipAccounts());
        assertEquals(3, response.months().size());
        assertEquals(new AdminFinancialStatsResponse.Month(
                activityMonth.toString(), 250_000L, 2L, 1L, 500_000L, 1L),
                response.months().get(1));
        assertEquals(new AdminFinancialStatsResponse.Month(
                fromMonth.toString(), 0L, 0L, 0L, 0L, 0L),
                response.months().get(0));
    }

    @Test
    void rejectsInvalidOrOverlongMonthRangesBeforeQuerying() {
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        BillingService service = service(jdbc);

        assertThrows(ResponseStatusException.class,
                () -> service.adminFinancialStats("2026-13", "2026-12"));
        assertThrows(ResponseStatusException.class,
                () -> service.adminFinancialStats("2023-01", "2026-12"));
        verifyNoInteractions(jdbc);
    }

    private BillingService service(JdbcTemplate jdbc) {
        return new BillingService(
                null, null, null, null, null, null, null, null, null, null,
                null, null, null, null, jdbc, new BillingProductCatalog(), null, null,
                mock(PlatformTransactionManager.class));
    }
}
