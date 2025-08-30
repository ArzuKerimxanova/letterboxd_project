package org.example.letterboxd.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentDto {
    private Long userId;
    private Long movieId;
    private String content;
}
