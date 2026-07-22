package com.library.library.strategy;


import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("vipPenaltyStrategy")
public class VipPenaltyStrategy implements PenaltyStrategy {
    private static final BigDecimal DAILY_RATE = new BigDecimal("2000");

    @Override
    public BigDecimal calculate(long daysOverdue) {
        return DAILY_RATE.multiply(BigDecimal.valueOf(daysOverdue));
    }
}