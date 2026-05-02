package com.guess.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(name = "total_score")
    private int totalScore = 0;

    @Column(name = "games_won")
    private int gamesWon = 0;

    @Column(name = "games_played")
    private int gamesPlayed = 0;

    @Column(name = "max_level_reached")
    private int maxLevelReached = 1;

    @OneToMany(mappedBy = "player",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<SavedGame> savedGames;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String u) { this.username = u; }
    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int s) { this.totalScore = s; }
    public int getGamesWon() { return gamesWon; }
    public void setGamesWon(int w) { this.gamesWon = w; }
    public int getGamesPlayed() { return gamesPlayed; }
    public void setGamesPlayed(int p) { this.gamesPlayed = p; }
    public int getMaxLevelReached() { return maxLevelReached; }
    public void setMaxLevelReached(int l) { this.maxLevelReached = l; }
    public List<SavedGame> getSavedGames() { return savedGames; }
    public void setSavedGames(List<SavedGame> s) { this.savedGames = s; }
}