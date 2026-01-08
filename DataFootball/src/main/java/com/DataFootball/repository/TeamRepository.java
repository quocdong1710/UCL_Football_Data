package com.DataFootball.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DataFootball.entity.Team;

//repo all team in c1
public interface TeamRepository extends JpaRepository<Team, Long> {
}
