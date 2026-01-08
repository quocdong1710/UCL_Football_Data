package com.DataFootball.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.DataFootball.dto.response.PlayerInfoResponse;
import com.DataFootball.entity.PlayerInfo;

@Mapper(componentModel = "spring", uses = { TeamMapper.class, DateTimeMapper.class })
public interface PlayerInfoMapper {
    @Mapping(source = "team", target = "currentTeam")
    PlayerInfoResponse toPlayerInfoResponse(PlayerInfo playerInfo);
}
