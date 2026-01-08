package com.DataFootball.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DataFootball.dto.response.APIResponse;
import com.DataFootball.dto.response.PlayerInfoResponse;
import com.DataFootball.service.PlayerInfoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
@Slf4j
public class PlayerController {
    private final PlayerInfoService playerInfoService;

    @GetMapping("/{playerId}")
    public APIResponse<PlayerInfoResponse> getInfoPlayer(@PathVariable("playerId") Long playerId) {
        return APIResponse.<PlayerInfoResponse>builder()
                .result(playerInfoService.getInfoPlayer(playerId))
                .build();
    }

}
