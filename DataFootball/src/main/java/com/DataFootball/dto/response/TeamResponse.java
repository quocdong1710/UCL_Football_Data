package com.DataFootball.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class TeamResponse {
    Long id;
    String name;
    String shortName;
    String tla;
    String crest; // URL to the team's crest image
    String leagueCrest; // URL to the league's crest image
}
