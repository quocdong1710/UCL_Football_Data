package com.DataFootball.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Builder
public class Team {
    @Id
    Long id;
    String name;
    String shortName;
    String tla;
    String crest; // URL to the team's crest image
    String leagueCrest; // URL to the league's crest image
}
