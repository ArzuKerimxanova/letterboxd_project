package org.example.letterboxd.mapper;


import org.example.letterboxd.entity.Comment;
import org.example.letterboxd.model.CommentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    Comment toCommentEntity(CommentDto commentDto);
    CommentDto toCommentDto(Comment comment);
}
