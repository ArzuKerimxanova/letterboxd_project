package org.example.letterboxd.mapper;


import org.example.letterboxd.entity.Watchlist;
import org.example.letterboxd.model.WatchlistDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WatchlistMapper {
    Watchlist toEntity(Watchlist watchlist);
    WatchlistDto toDto(Watchlist watchlist);
}
