package com.edahzdralovic.cinemabh.repository;

import com.edahzdralovic.cinemabh.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

import java.util.List;

public interface GenreRepository
        extends JpaRepository<Genre, Long>, JpaSpecificationExecutor<Genre> {
}