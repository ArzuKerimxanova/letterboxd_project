package org.example.letterboxd.service;

import lombok.RequiredArgsConstructor;
import org.example.letterboxd.entity.Comment;
import org.example.letterboxd.entity.Movie;
import org.example.letterboxd.entity.Users;
import org.example.letterboxd.exception.NotFoundException;
import org.example.letterboxd.mapper.CommentMapper;
import org.example.letterboxd.model.CommentDto;
import org.example.letterboxd.repository.CommentRepository;
import org.example.letterboxd.repository.MovieRepository;
import org.example.letterboxd.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final CommentMapper commentMapper;


    public void addComment(CommentDto commentDto) {
        Movie movie=movieRepository.findById(commentDto.getMovieId()).
                orElseThrow(()-> new NotFoundException("Movie not found"));

        Users users=userRepository.findById(commentDto.getUserId()).
                orElseThrow(()-> new NotFoundException("User not found"));
        Comment comment=commentMapper.toCommentEntity(commentDto);
        comment.setMovie(movie);
        comment.setUsers(users);
        commentRepository.save(comment);
    }

    public List<CommentDto> getAllCommentsByMovie(Long movieId) {
        Movie movie=movieRepository.findById(movieId).
                orElseThrow(()-> new NotFoundException("Movie not found"));
        List<Comment> comments=commentRepository.findByMovie(movie);
        return comments.stream().map(commentMapper::toCommentDto).toList();
    }

    public List<CommentDto> getAllCommentsByUser(Long userId) {
        Users user=userRepository.findById(userId).orElseThrow(()->new NotFoundException("User not found"));
        List<Comment> comments=commentRepository.findByUsers(user);
        return comments.stream().map(commentMapper::toCommentDto).toList();
    }

    public void deleteComment(Long commentId) {
        Comment comment=commentRepository.findById(commentId).
                orElseThrow(()->new NotFoundException("Comment not found"));
        commentRepository.delete(comment);
    }
}
