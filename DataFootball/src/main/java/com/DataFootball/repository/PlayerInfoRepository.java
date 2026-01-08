package com.DataFootball.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DataFootball.entity.PlayerInfo;

// repo 
public interface PlayerInfoRepository extends JpaRepository<PlayerInfo, Long> {

}
