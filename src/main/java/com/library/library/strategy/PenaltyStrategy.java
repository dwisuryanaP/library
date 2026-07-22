package com.library.library.strategy;

import java.math.BigDecimal;

public interface PenaltyStrategy {
    BigDecimal calculate(long daysOverdue);
}