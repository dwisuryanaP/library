package com.library.library.controller;

import com.library.library.dto.RentalSummaryDto;
import com.library.library.repository.TopBookProjection;
import com.library.library.service.RentalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<RentalSummaryDto>> getOverdueRentals() {
        return ResponseEntity.ok(rentalService.getOverdueRentalsSummary());
    }

    @GetMapping("/top-books")
    public ResponseEntity<List<TopBookProjection>> getTopBooks() {
        return ResponseEntity.ok(rentalService.getTopPopularBooks());
    }
}