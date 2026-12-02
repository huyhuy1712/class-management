package com.classmanagement.backend.dto.billing;

import java.util.List;

public record AdminFinancialStatsResponse(
        String fromMonth,
        String toMonth,
        long activeVipAccounts,
        List<Month> months) {
    public record Month(
            String month,
            long vipRevenueVnd,
            long vipInvoiceCount,
            long vipBuyerCount,
            long pointsRevenueVnd,
            long pointsInvoiceCount) {}
}
