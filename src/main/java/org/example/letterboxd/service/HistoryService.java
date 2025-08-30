package org.example.letterboxd.service;


import lombok.RequiredArgsConstructor;
import org.example.letterboxd.entity.History;
import org.example.letterboxd.entity.Movie;
import org.example.letterboxd.entity.Users;
import org.example.letterboxd.exception.NotFoundException;
import org.example.letterboxd.mapper.HistoryMapper;
import org.example.letterboxd.model.HistoryDto;
import org.example.letterboxd.repository.HistoryRepository;
import org.example.letterboxd.repository.MovieRepository;
import org.example.letterboxd.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HistoryService {
    private final HistoryRepository historyRepository;
    private final HistoryMapper historyMapper;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;


    public void addHistory(Long userId,Long movieId) {
        Users users = userRepository.findById(userId).
                orElseThrow(()-> new NotFoundException("User not found"));

        Movie movie = movieRepository.findById(movieId).
                orElseThrow(()-> new NotFoundException("Movie not found"));
        History history = new History();
        history.setUsers(users);
        history.setMovie(movie);
        history.setWatchedDate(LocalDate.now());
        historyRepository.save(history);
    }

    public List<HistoryDto> getUserHistory(Long userId) {
        Users users =userRepository.findById(userId).
                orElseThrow(()-> new NotFoundException("User not found"));

        List<History> historyList = historyRepository.findByUsers(users);
        return historyList.stream()
                .map(historyMapper::toHistoryDto)
                .collect(Collectors.toList());

    }
}
