package org.example.letterboxd.controller;


import lombok.RequiredArgsConstructor;
import org.example.letterboxd.entity.Watchlist;
import org.example.letterboxd.model.WatchlistDto;
import org.example.letterboxd.repository.WatchlistRepository;
import org.example.letterboxd.service.WatchlistService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WatchlistController {
    private final WatchlistService watchlistService;


    @PostMapping
    public void addToWatchlist(WatchlistDto watchlistDto) {
        watchlistService.addToWatchlist(watchlistDto);
    }


    @DeleteMapping
    public void deleteFromWatchlist(Long watchlistId) {
        watchlistService.deleteFromWatchlist(watchlistId);
    }
}
