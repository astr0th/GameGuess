package com.guess.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "saved_games")
public class SavedGame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    @Column(name = "celebrity_id")
    private Long celebrityId;

    private int score = 0;

    @Column(name = "questions_left")
    private int questionsLeft = 9;

    @Column(name = "time_left_seconds")
    private long timeLeftSeconds = 540;

    private int level = 1;

    @Column(name = "saved_at")
    private LocalDateTime savedAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Player getPlayer() { return player; }
    public void setPlayer(Player p) { this.player = p; }
    public Long getCelebrityId() { return celebrityId; }
    public void setCelebrityId(Long c) { this.celebrityId = c; }
    public int getScore() { return score; }
    public void setScore(int s) { this.score = s; }
    public int getQuestionsLeft() { return questionsLeft; }
    public void setQuestionsLeft(int q) { this.questionsLeft = q; }
    public long getTimeLeftSeconds() { return timeLeftSeconds; }
    public void setTimeLeftSeconds(long t) { this.timeLeftSeconds = t; }
    public int getLevel() { return level; }
    public void setLevel(int l) { this.level = l; }
    public LocalDateTime getSavedAt() { return savedAt; }
    public void setSavedAt(LocalDateTime d) { this.savedAt = d; }
}