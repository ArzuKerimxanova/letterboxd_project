package org.example.letterboxd.repository;

import org.example.letterboxd.entity.Comment;
import org.example.letterboxd.entity.Movie;
import org.example.letterboxd.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByMovie(Movie movie);
    List<Comment> findByUsers(Users users);
}
