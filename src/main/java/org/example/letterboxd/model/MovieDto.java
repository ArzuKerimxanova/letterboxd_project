package org.example.letterboxd.model;


import lombok.Getter;
import lombok.Setter;
import org.example.letterboxd.validation.ValidYear;

import java.time.LocalDate;

@Getter
@Setter
public class MovieDto {
    private String title;
    private String director;
    @ValidYear
    private Integer year;
    private String genre;
    private String country;
    private String language;
}
