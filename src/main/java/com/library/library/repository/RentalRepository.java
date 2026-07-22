package com.library.library.repository;

import com.library.library.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByStatus(String status);

    @Query(value = """
        WITH RentalStats AS (
            SELECT 
                b.id AS bookId,
                b.title AS title,
                b.category AS category,
                COUNT(r.id) AS totalRentals,
                DENSE_RANK() OVER (PARTITION BY b.category ORDER BY COUNT(r.id) DESC) AS categoryRank
            FROM books b
            JOIN rentals r ON b.id = r.book_id
            WHERE r.rent_date >= ADD_MONTHS(SYSDATE, -3)
            GROUP BY b.id, b.title, b.category
        )
        SELECT bookId, title, category, totalRentals, categoryRank
        FROM RentalStats
        WHERE categoryRank <= 3
        """, nativeQuery = true)
    List<TopBookProjection> findTop3BooksPerCategoryQuarterly();
}