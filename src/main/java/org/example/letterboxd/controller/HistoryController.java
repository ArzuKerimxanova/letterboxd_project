package org.example.letterboxd.controller;

import lombok.RequiredArgsConstructor;
import org.example.letterboxd.model.HistoryDto;
import org.example.letterboxd.service.HistoryService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/history")
@RequiredArgsConstructor
public class HistoryController {
    private final HistoryService historyService;

    @PostMapping
    public void addHistory(Long userId,Long movieId){
        historyService.addHistory(userId,movieId);
    }

    @GetMapping
    public List<HistoryDto> getUserHistory(Long userId){
        return historyService.getUserHistory(userId);
    }
}
