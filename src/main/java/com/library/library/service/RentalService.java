package com.library.library.service;

import com.library.library.dto.RentalSummaryDto;
import com.library.library.entity.Rental;
import com.library.library.repository.RentalRepository;
import com.library.library.repository.TopBookProjection;
import com.library.library.strategy.PenaltyStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final Map<String, PenaltyStrategy> penaltyStrategies;

    public RentalService(RentalRepository rentalRepository, Map<String, PenaltyStrategy> penaltyStrategies) {
        this.rentalRepository = rentalRepository;
        this.penaltyStrategies = penaltyStrategies;
    }

    public List<RentalSummaryDto> getOverdueRentalsSummary() {
        List<Rental> activeRentals = rentalRepository.findByStatus("ACTIVE");
        LocalDate today = LocalDate.now();


        return activeRentals.stream()
                .filter(rental -> rental.getDueDate() != null && rental.getDueDate().isBefore(today))
                .map(rental -> {
                    long daysOverdue = ChronoUnit.DAYS.between(rental.getDueDate(), today);


                    String strategyBeanName = rental.getMemberType().toLowerCase() + "PenaltyStrategy";
                    PenaltyStrategy strategy = penaltyStrategies.getOrDefault(
                            strategyBeanName,
                            penaltyStrategies.get("standardPenaltyStrategy")
                    );

                    BigDecimal penalty = strategy.calculate(daysOverdue);

                    return new RentalSummaryDto(
                            rental.getRentalCode(),
                            rental.getMemberName(),
                            rental.getBook().getTitle(),
                            daysOverdue,
                            penalty
                    );
                })
                .sorted(Comparator.comparing(RentalSummaryDto::penaltyFee).reversed())
                .collect(Collectors.toList());
    }

    public List<TopBookProjection> getTopPopularBooks() {
        return rentalRepository.findTop3BooksPerCategoryQuarterly();
    }
}
