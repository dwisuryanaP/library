package com.library.library.repository;

public interface TopBookProjection {
    Long getBookId();
    String getTitle();
    String getCategory();
    Long getTotalRentals();
    Integer getCategoryRank();
}