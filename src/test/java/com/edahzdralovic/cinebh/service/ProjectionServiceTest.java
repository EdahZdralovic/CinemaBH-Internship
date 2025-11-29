package com.edahzdralovic.cinebh.service;

import com.edahzdralovic.cinemabh.dto.ProjectionDto;
import com.edahzdralovic.cinemabh.mapper.ProjectionMapper;
import com.edahzdralovic.cinemabh.model.Projection;
import com.edahzdralovic.cinemabh.repository.ProjectionRepository;
import com.edahzdralovic.cinemabh.service.ProjectionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class ProjectionServiceTest {
    @Mock
    ProjectionRepository projectionRepository;

    @Mock
    ProjectionMapper projectionMapper;

    @InjectMocks
    ProjectionService projectionService;

    @Test
    void shouldRemoveDuplicatesAndReturnSortedList() {
        Projection p1 = new Projection();
        Projection p2 = new Projection();
        Projection p3 = new Projection();

        List<Projection> projections = List.of(p1, p2, p3);

        Mockito.when(projectionRepository.findAll(Mockito.any(Specification.class)))
                .thenReturn(projections);

        ProjectionDto dto1 = new ProjectionDto(0L, "08:00");
        ProjectionDto dto2 = new ProjectionDto(1L, "08:00"); // duplicate name
        ProjectionDto dto3 = new ProjectionDto(2L, "21:00");

        Mockito.when(projectionMapper.toDto(Mockito.any()))
                .thenReturn(dto1, dto2, dto3);

        List<ProjectionDto> result = projectionService.getProjectionsTime(
                List.of(),
                List.of(),
                List.of(),
                "2024-12-01"
        );
        assertEquals(2, result.size());
        assertEquals("08:00", result.get(0).name());
        assertEquals("21:00", result.get(1).name());

        Mockito.verify(projectionRepository, times(1))
                .findAll(Mockito.any(Specification.class));
    }
}
