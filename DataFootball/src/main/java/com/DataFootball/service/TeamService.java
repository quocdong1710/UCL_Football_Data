package com.DataFootball.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.DataFootball.dto.response.PlayerResponse;
import com.DataFootball.dto.response.TeamResponse;
import com.DataFootball.entity.Player;
import com.DataFootball.entity.Team;
import com.DataFootball.exception.AppException;
import com.DataFootball.exception.ErrorCode;
import com.DataFootball.leagueSetup.AreaToLeagueEmblemMapper;
import com.DataFootball.leagueSetup.DomesticLeagueCode;
import com.DataFootball.leagueSetup.SpecialNameToFind;
import com.DataFootball.mapper.PlayerMapper;
import com.DataFootball.mapper.TeamMapper;
import com.DataFootball.repository.PlayerRepository;
import com.DataFootball.repository.TeamRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Service
@Slf4j
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class TeamService {
    TeamMapper teamMapper;
    TeamRepository teamRepository;
    RestTemplate restTemplate;
    ObjectMapper objectMapper;
    PlayerMapper playerMapper;
    PlayerRepository playerRepository;
    @NonFinal
    @Value("${football.api.token}")
    private String apiToken;
    private String BASE = "https://api.football-data.org/v4/";

    private HttpEntity<Void> headersEntity() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Auth-Token", apiToken);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        return new HttpEntity<>(headers);
    }

    public List<TeamResponse> getChampionLeagueAllTeams() {
        Set<DomesticLeagueCode> preferredLeagues = DomesticLeagueCode.getAllLeagues();
        String url = BASE + "competitions/CL/teams";
        ResponseEntity<JsonNode> response = restTemplate.exchange(url, HttpMethod.GET, headersEntity(), JsonNode.class);
        List<TeamResponse> teamResponses = new ArrayList<>();
        JsonNode teams = response.getBody().path("teams");
        if (teams.isArray()) {
            for (JsonNode node : teams) {
                try {
                    // convert json node to team entity
                    Team team = objectMapper.treeToValue(node, Team.class);

                    // Normalize special team names
                    if (SpecialNameToFind.isSpecial(team.getName())) {
                        team.setShortName(SpecialNameToFind.normalize(team.getName()));
                    }

                    // get league logo
                    String leagueCrest = null;
                    JsonNode competitions = node.path("runningCompetitions");
                    if (competitions.isArray()) {
                        // look for preferred domestic leagues
                        for (JsonNode comp : competitions) {
                            String code = comp.path("code").asText().toUpperCase();
                            log.info("code: {}", code);
                            try {
                                DomesticLeagueCode leagueCode = DomesticLeagueCode.valueOf(code);
                                if (preferredLeagues.contains(leagueCode)) {
                                    leagueCrest = comp.path("emblem").asText(null);
                                    break;
                                }
                            } catch (Exception e) {
                                continue;
                            }
                        }
                    }
                    // use areaCode if null
                    if (leagueCrest == null) {
                        String areaCode = node.path("area").path("code").asText().toUpperCase();
                        leagueCrest = AreaToLeagueEmblemMapper.getLeagueEmblemByArea(areaCode);
                        break;
                    }

                    // save team to database if not exists
                    if (!teamRepository.existsById(team.getId())) {
                        teamRepository.save(team);
                    }

                    // convert team entity to team response
                    TeamResponse teamResponse = teamMapper.toTeamResponse(team);
                    teamResponse.setLeagueCrest(leagueCrest);

                    // Check SpecialNameToFind

                    // add team response to result list
                    teamResponses.add(teamResponse);
                } catch (JsonProcessingException e) {
                    log.error("Error parsing team JSON: {}", node.toPrettyString(), e);
                    throw new AppException(ErrorCode.JSON_PARSE_ERROR);
                }
            }
        }
        return teamResponses;
    }
}