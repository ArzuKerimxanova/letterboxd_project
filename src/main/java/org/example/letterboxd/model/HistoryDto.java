package org.example.letterboxd.model;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class HistoryDto {
    private Long userId;
    private Long movieId;
    private LocalDate watchedDate;
}
