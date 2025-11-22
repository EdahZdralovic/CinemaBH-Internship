package com.edahzdralovic.cinemabh.dto;

import org.hibernate.boot.jaxb.internal.stax.LocalSchemaLocator;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public record MovieFilterParams(
        Set<Long> cityId,
        Set<Long> venueId,
        Set<Long> genreIds,
        LocalDate fromDate,
        LocalDate toDate,
        String q,
        LocalDate selectedDate,
        List<String> projectionTimes
) {
    public boolean isEmpty() {
        return (cityId == null || cityId.isEmpty())
                && (venueId == null || venueId.isEmpty())
                && (genreIds == null || genreIds.isEmpty())
                && fromDate == null
                && toDate == null
                && selectedDate == null
                && (q == null || q.isBlank());
    }
}