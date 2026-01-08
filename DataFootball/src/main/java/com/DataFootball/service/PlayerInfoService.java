package com.DataFootball.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.DataFootball.dto.response.PlayerInfoResponse;
import com.DataFootball.entity.PlayerInfo;
import com.DataFootball.exception.AppException;
import com.DataFootball.exception.ErrorCode;
import com.DataFootball.mapper.PlayerInfoMapper;
import com.DataFootball.repository.PlayerInfoRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class PlayerInfoService {
    PlayerInfoMapper playerInfoMapper;
    PlayerInfoRepository playerInfoRepository;
    RestTemplate restTemplate;
    ObjectMapper objectMapper;

    @NonFinal
    @Value("${football.api.token}")
    protected String apiToken;

    public PlayerInfoResponse getInfoPlayer(Long playerInfoId) {
        if (playerInfoRepository.existsById(playerInfoId)) {
            PlayerInfo playerInfo = playerInfoRepository.findById(playerInfoId)
                    .orElseThrow(() -> new AppException(ErrorCode.PLAYER_NOT_FOUND));
            return playerInfoMapper.toPlayerInfoResponse(playerInfo);
        }
        String url = "https://api.football-data.org/v4/persons/{playerInfoId}";
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Auth-Token", apiToken);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            log.info("find player by id: {}", playerInfoId);
            ResponseEntity<JsonNode> response = restTemplate.exchange(url, HttpMethod.GET, entity, JsonNode.class,
                    playerInfoId);

            JsonNode playerNode = response.getBody();
            if (playerNode == null || !playerNode.isObject()) {
                throw new AppException(ErrorCode.PLAYER_NOT_FOUND);
            }

            PlayerInfo playerInfo = objectMapper.readerFor(PlayerInfo.class).readValue(playerNode);
            playerInfoRepository.save(playerInfo);

            return playerInfoMapper.toPlayerInfoResponse(playerInfo);
        } catch (HttpClientErrorException.NotFound e) {
            throw new AppException(ErrorCode.PLAYER_NOT_FOUND);
        } catch (Exception e) {
            log.error("Can't find player by error: ", e);
            throw new AppException(ErrorCode.INTERNAL_SERVER_ERROR);
        }

    }

}
