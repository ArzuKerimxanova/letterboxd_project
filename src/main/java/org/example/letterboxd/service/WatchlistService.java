package org.example.letterboxd.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.letterboxd.entity.Watchlist;
import org.example.letterboxd.exception.ExistsException;
import org.example.letterboxd.exception.NotFoundException;
import org.example.letterboxd.model.WatchlistDto;
import org.example.letterboxd.repository.WatchlistRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WatchlistService {
    private final WatchlistRepository watchlistRepository;


    public void addToWatchlist(WatchlistDto watchlistDto) {
        if (watchlistRepository.findByMovieId(watchlistDto.getMovieId()).isPresent()) {
            log.error("Movie with ID {} already exists in watchlist", watchlistDto.getMovieId());
            throw new ExistsException("Already added to watchlist");
        }
        Watchlist watchlist = new Watchlist();
        watchlist.setMovie(movie);
        watchlistRepository.save(watchlist);
        log.info("Movie {} added to watchlist", movieId);

    }


    public void deleteFromWatchlist(Long watchlistId) {
        Watchlist watchlistEntity = watchlistRepository.findById(watchlistId)
                .orElseThrow(() -> new NotFoundException("Watchlist not found"));
        watchlistRepository.delete(watchlistEntity);
    }
}
