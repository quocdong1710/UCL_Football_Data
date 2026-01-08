package com.DataFootball.dto.response;

import lombok.Data;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.List;

@Data
public class PlayerInfoResponse {
    private Long id;
    private String name;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String nationality;
    private String position;
    private Integer shirtNumber;
    private ZonedDateTime lastUpdated;
    private CurrentTeamResponse currentTeam;
    private String portraitUrl;

    @Data
    public static class CurrentTeamResponse {
        private AreaResponse area;
        private Long id;
        private String name;
        private String shortName;
        private String tla;
        private String crest;
        private String address;
        private String website;
        private Integer founded;
        private String clubColors;
        private String venue;

        private List<CompetitionResponse> runningCompetitions;
        private ContractResponse contract;
    }

    @Data
    public static class AreaResponse {
        private Long id;
        private String name;
        private String code;
        private String flag;
    }

    @Data
    public static class CompetitionResponse {
        private Long id;
        private String name;
        private String code;
        private String type;
        private String emblem;
    }

    @Data
    public static class ContractResponse {
        private String start; // "2021-08"
        private String until; // "2023-06"
    }
}
