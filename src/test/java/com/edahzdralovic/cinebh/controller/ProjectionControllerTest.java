package com.edahzdralovic.cinemabh.controller;

import com.edahzdralovic.cinemabh.dto.ProjectionDto;
import com.edahzdralovic.cinemabh.service.ProjectionService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProjectionController.class)
class ProjectionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectionService projectionService;

    @Test
    void shouldReturnProjectionTimes() throws Exception {

        var dto1 = new ProjectionDto(1L, "08:00");
        var dto2 = new ProjectionDto(2L, "21:00");

        Mockito.when(projectionService.getProjectionsTime(
                anyList(),
                anyList(),
                anyList(),
                anyString()
        )).thenReturn(List.of(dto1, dto2));

        mockMvc.perform(get("/api/projections/times")
                        .param("cityId", "1")
                        .param("venueId", "2")
                        .param("genreIds", "3")
                        .param("selectedDate", "2024-12-01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("08:00"))
                .andExpect(jsonPath("$[1].name").value("21:00"));

        Mockito.verify(projectionService).getProjectionsTime(
                List.of(1L),
                List.of(2L),
                List.of(3L),
                "2024-12-01"
        );
    }
}

