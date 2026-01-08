package com.DataFootball.mapper;

import org.mapstruct.Mapper;

import com.DataFootball.dto.response.PlayerResponse;
import com.DataFootball.entity.Player;

@Mapper(componentModel = "spring")
public interface PlayerMapper {
    PlayerResponse toPlayerResponse(Player player);
}
