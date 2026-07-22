package com.library.library.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "rentals")
@Getter @Setter
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rentalCode;
    private String memberName;
    private String memberType; // STANDARD or VIP
    private LocalDate rentDate;
    private LocalDate dueDate;
    private String status; // ACTIVE, RETURNED

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private Book book;
}