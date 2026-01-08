package com.DataFootball.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.util.UriUtils;

import com.DataFootball.dto.response.PlayerResponse;
import com.DataFootball.entity.Player;
import com.DataFootball.exception.AppException;
import com.DataFootball.exception.ErrorCode;
import com.DataFootball.mapper.PlayerMapper;
import com.DataFootball.repository.PlayerRepository;
import com.DataFootball.repository.TeamRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import ch.qos.logback.core.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class APIFootballervice {

    RestTemplate restTemplate;
    ObjectMapper objectMapper;
    TeamRepository teamRepository;
    PlayerMapper playerMapper;
    String BASE = "https://v3.football.api-sports.io";

    @Value("${football.api.api_football}")
    @NonFinal
    String API_FOOTBALL_KEY;

    public List<PlayerResponse> getPlayersNode(Long teamIdfbdata /* String teamName */) {
        var team = teamRepository.findById(teamIdfbdata);

        // short name
        String teamNameShort = team.get().getShortName();
        teamNameShort = normalizeName(teamNameShort);
        log.info("Normalized team name: {}", teamNameShort);

        // full name
        String teamName = team.get().getShortName();
        teamName = normalizeName(teamName);
        log.info("Normalized team name: {}", teamNameShort);
        // https://v3.football.api-sports.io/teams?search=
        // resolve
        List<PlayerResponse> playerResponses = new ArrayList<>();
        String encodedTeamName = teamNameShort;
        String searchTeamPlayer = BASE + "/teams?search=" + encodedTeamName;
        // String searchTeamByTLA = BASE + "/team?"
        ResponseEntity<JsonNode> responseTeamJson = restTemplate.exchange(searchTeamPlayer, HttpMethod.GET,
                headersEntity(), JsonNode.class);

        // find team id from team name
        JsonNode response = responseTeamJson.getBody() != null ? responseTeamJson.getBody().path("response") : null;
        JsonNode teamNode = response.get(0);
        // get team id
        int teamId = teamNode.path("team").path("id").asInt();

        // search players by team id
        String urlPlayersTeam = BASE + "/players/squads?team=" + teamId;

        ResponseEntity<JsonNode> responsePlayersJson = restTemplate.exchange(urlPlayersTeam, HttpMethod.GET,
                headersEntity(), JsonNode.class);

        JsonNode playersResponse = responsePlayersJson.getBody() != null
                ? responsePlayersJson.getBody().path("response")
                : null;
        if (playersResponse == null || !playersResponse.isArray() || playersResponse.size() == 0) {
            log.warn("Players response is empty for teamId: {}", teamId);
            return playerResponses;
        }
        JsonNode playersNode = playersResponse.get(0).path("players");
        if (playersNode == null || !playersNode.isArray()) {
            log.warn("Players node missing or not array for teamId: {}", teamId);
            return playerResponses;
        }

        for (JsonNode playerNode : playersNode) {
            // log.info("playerNode json: {}", playerNode.toString());
            try {
                Player player = new Player();
                player.setName(playerNode.path("name").asText(""));
                // player.setNationality(playerNode.path("nationality").asText(""));
                player.setPosition(playerNode.path("position").asText(""));
                String dateBornStr = playerNode.path("date_of_birth").asText("");
                // if (!dateBornStr.isEmpty()) {
                // try {
                // java.time.LocalDate dateBorn = java.time.LocalDate.parse(dateBornStr);
                // player.setDateOfBirth(dateBorn);
                // } catch (java.time.format.DateTimeParseException e) {
                // log.warn("Failed to parse dateBorn: {}", dateBornStr, e);
                // }
                // }
                player.setShirtNumber(playerNode.path("number").asInt(0));
                player.setPortraitUrl(playerNode.path("photo").asText(""));
                player.setAge(playerNode.path("age").asInt(0));

                PlayerResponse playerResponse = playerMapper.toPlayerResponse(player);
                playerResponses.add(playerResponse);
            } catch (Exception e) {
                log.error("Error processing player node: {}", playerNode, e);
            }
        }

        return playerResponses;
    }

    private HttpEntity<Void> headersEntity() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-apisports-key", API_FOOTBALL_KEY);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        return new HttpEntity<>(headers);
    }

    private String normalizeName(String s) {
        if (s == null) {
            return "";
        }

        // Bỏ dấu tiếng Việt (accents)
        String n = java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        // Chuyển về thường, thay ký tự lạ thành khoảng trắng
        n = n.toLowerCase()
                .replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        // Loại bỏ "fc" nếu ở đầu hoặc cuối (kể cả có khoảng trắng)
        n = n.replaceAll("^(fc\\s+)", ""); // FC ở đầu
        n = n.replaceAll("(\\s+fc)$", ""); // FC ở cuối

        return n.trim();
    }

}
