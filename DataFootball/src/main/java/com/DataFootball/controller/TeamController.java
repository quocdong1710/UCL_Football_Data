package com.DataFootball.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DataFootball.dto.response.APIResponse;
import com.DataFootball.dto.response.PlayerResponse;
import com.DataFootball.dto.response.TeamResponse;
import com.DataFootball.service.TeamService;
import com.DataFootball.service.APIFootballervice;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/teams")
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class TeamController {
    TeamService teamService;
    APIFootballervice apiFootballervice;

    @GetMapping("/getAllTeams")
    APIResponse<List<TeamResponse>> getChampionLeagueAllTeams() {
        return APIResponse.<List<TeamResponse>>builder()
                .result(teamService.getChampionLeagueAllTeams())
                .build();
    }

    @GetMapping("/{teamId}")
    APIResponse<List<PlayerResponse>> getPlayers(@PathVariable("teamId") Long teamId)
            throws JsonProcessingException {
        return APIResponse.<List<PlayerResponse>>builder()
                .result(apiFootballervice.getPlayersNode(teamId))
                .build();
    }

}
