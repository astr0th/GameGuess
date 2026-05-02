package com.guess.repository;

import com.guess.model.Player;
import com.guess.model.SavedGame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SavedGameRepository
        extends JpaRepository<SavedGame, Long> {
    List<SavedGame> findByPlayer(Player player);
}