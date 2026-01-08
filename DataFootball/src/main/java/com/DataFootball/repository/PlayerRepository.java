package com.DataFootball.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DataFootball.entity.Player;

// repo player in 1 team
public interface PlayerRepository extends JpaRepository<Player, Long> {

}
