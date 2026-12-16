package org.example.repository;

import org.example.entity.Match;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;


public interface MatchRepository extends JpaRepository<Match, Integer> {

    @Query("SELECT m FROM Match m " +
            "WHERE LOWER(m.player1.name) LIKE LOWER(CONCAT('%', :playerName, '%')) " +
            "OR LOWER(m.player2.name) LIKE LOWER(CONCAT('%', :playerName, '%'))")
    Page<Match> findMatchesByPlayersName(@Param("playerName") String playerName, Pageable pageable);

}
