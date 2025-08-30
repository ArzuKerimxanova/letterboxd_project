package org.example.letterboxd.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Watchlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name="movie_id")
    private Movie movie;
}
