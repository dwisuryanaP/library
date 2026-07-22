package com.library.library.dto;

import java.math.BigDecimal;

public record RentalSummaryDto(
        String rentalCode,
        String memberName,
        String bookTitle,
        long daysOverdue,
        BigDecimal penaltyFee
) {}
