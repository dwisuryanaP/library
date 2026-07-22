package com.library.library.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("standardPenaltyStrategy")
public class StandardPenaltyStrategy implements PenaltyStrategy {
    private static final BigDecimal DAILY_RATE = new BigDecimal("5000");

    @Override
    public BigDecimal calculate(long daysOverdue) {
        return DAILY_RATE.multiply(BigDecimal.valueOf(daysOverdue));
    }
}