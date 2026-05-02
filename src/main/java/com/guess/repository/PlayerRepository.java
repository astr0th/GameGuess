package com.guess.repository;

import com.guess.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PlayerRepository
        extends JpaRepository<Player, Long> {
    Optional<Player> findByUsername(String username);
}