package org.example.letterboxd.controller;

import lombok.RequiredArgsConstructor;
import org.example.letterboxd.model.CommentDto;
import org.example.letterboxd.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comments")
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    public void addComment(CommentDto commentDto) {
        commentService.addComment(commentDto);
    }

    @GetMapping("/movie/{movieId}")
    public List<CommentDto> getAllCommentsByMovie(Long movieId) {
        return commentService.getAllCommentsByMovie(movieId);
    }

    @GetMapping("/users/{userId}")
    public List<CommentDto> getAllCommentsByUser(Long userId) {
        return commentService.getAllCommentsByUser(userId);
    }


    @DeleteMapping("/{commentId}")
    public void deleteComment(Long commentId) {
        commentService.deleteComment(commentId);
    }
}
