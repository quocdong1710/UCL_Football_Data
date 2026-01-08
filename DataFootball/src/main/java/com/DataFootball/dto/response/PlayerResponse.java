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
public class PlayerResponse {
    Long id;
    String name;
    String position;
    // String nationality;
    Integer shirtNumber;
    // String dateOfBirth;
    String portraitUrl;
    Integer age;
}
