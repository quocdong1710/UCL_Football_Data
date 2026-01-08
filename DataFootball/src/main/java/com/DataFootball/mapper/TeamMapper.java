package com.DataFootball.mapper;

import org.mapstruct.Mapper;

import com.DataFootball.dto.response.PlayerInfoResponse;
import com.DataFootball.dto.response.TeamResponse;
import com.DataFootball.entity.Team;

@Mapper(componentModel = "spring")
public interface TeamMapper {
    TeamResponse toTeamResponse(Team team);

    Team toTeam(PlayerInfoResponse.CurrentTeamResponse currentTeamResponse);
}
