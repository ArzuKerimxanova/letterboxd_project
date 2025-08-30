package org.example.letterboxd.repository;

import org.example.letterboxd.entity.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
    Optional<Watchlist> findByMovieId(Long movieId);
}
