package com.guess.service;

import com.guess.model.Player;
import com.guess.model.SavedGame;
import com.guess.repository.PlayerRepository;
import com.guess.repository.SavedGameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {

    private final PlayerRepository playerRepo;
    private final SavedGameRepository savedGameRepo;

    public PlayerService(PlayerRepository playerRepo,
                         SavedGameRepository savedGameRepo) {
        this.playerRepo = playerRepo;
        this.savedGameRepo = savedGameRepo;
    }

    @Transactional
    public Player getOrCreate(String username) {
        Optional<Player> existing =
                playerRepo.findByUsername(username);
        if (existing.isPresent()) return existing.get();
        Player p = new Player();
        p.setUsername(username);
        return playerRepo.save(p);
    }

    public int getMaxLevel(String username) {
        return playerRepo.findByUsername(username)
                .map(Player::getMaxLevelReached)
                .orElse(1);
    }

    @Transactional
    public void updateStats(String username, boolean won,
                            int score, int level) {
        Player player = getOrCreate(username);
        player.setGamesPlayed(player.getGamesPlayed() + 1);
        player.setTotalScore(player.getTotalScore() + score);
        if (won) {
            player.setGamesWon(player.getGamesWon() + 1);
            if (level >= player.getMaxLevelReached() && level < 3) {
                player.setMaxLevelReached(level + 1);
            }
        }
        playerRepo.save(player);
    }

    public List<SavedGame> getSavedGames(String username) {
        return playerRepo.findByUsername(username)
                .map(savedGameRepo::findByPlayer)
                .orElse(List.of());
    }
}