package com.edahzdralovic.cinemabh.dto;

import com.edahzdralovic.cinemabh.model.enums.PgRatingEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieDto {
    private Long id;
    private String title;
    private String language;
    private String synopsis;
    private Integer duration;
    private String coverImageUrl;
    private Date projectionStart;
    private Date projectionEnd;
    private PgRatingEnum pgRating;
    private BigDecimal imbdRating;
    private BigDecimal rottenTometosRating;
    private List<String> genres;
}
