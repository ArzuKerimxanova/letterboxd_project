package org.example.letterboxd.mapper;

import org.example.letterboxd.entity.History;
import org.example.letterboxd.model.HistoryDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HistoryMapper {
    History toHistoryEntity(HistoryDto historyDto);
    HistoryDto toHistoryDto(History history);
}
