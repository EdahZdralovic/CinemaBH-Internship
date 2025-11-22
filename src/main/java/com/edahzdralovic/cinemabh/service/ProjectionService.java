package com.edahzdralovic.cinemabh.service;
import com.edahzdralovic.cinemabh.dto.ProjectionDto;
import com.edahzdralovic.cinemabh.mapper.ProjectionMapper;
import com.edahzdralovic.cinemabh.repository.ProjectionRepository;
import com.edahzdralovic.cinemabh.repository.specification.ProjectionSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ProjectionService {

    private final ProjectionRepository projectionRepository;
    private final ProjectionMapper projectionMapper;

    public List<ProjectionDto> getProjectionsTime(
            List<Long> cityIds,
            List<Long> venueIds,
            List<Long> genreIds,
            LocalDate selectedDate
    ) {
        var spec = ProjectionSpecifications.filtered(cityIds, venueIds, genreIds, selectedDate);

        var list = projectionRepository.findAll(spec).stream()
                .map(projectionMapper::toDto)
                .toList();

        return list.stream()
                .collect(Collectors.toMap(
                        ProjectionDto::name,
                        dto -> dto,
                        (a, b) -> a,
                        LinkedHashMap::new
                ))
                .values().stream()
                .sorted(Comparator.comparing(ProjectionDto::name))
                .toList();
    }
}

