package com.guess.session;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GameSession implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long celebrityId;
    private Long playerId;
    private String playerName;
    private int score = 0;
    private int questionsLeft = 9;
    private long timeLeftSeconds = 540;
    private String lastQuestion;
    private String lastDetectedAttribute;
    private String lastDetectedValue;
    private String lastAnswer;
    private String difficulty = "easy";
    private int level = 1;
    private Boolean canAsk = Boolean.TRUE;

    // Historique pour stocker toutes les questions et réponses
    private List<String> questionsHistory = new ArrayList<>();
    private List<String> answersHistory = new ArrayList<>();
    private List<String> attributesHistory = new ArrayList<>();
    private List<String> valuesHistory = new ArrayList<>();

    // Ajoute une question et sa réponse à l'historique
    public void addToHistory(String question, String answer, String attribute, String value) {
        questionsHistory.add(question);
        answersHistory.add(answer);
        attributesHistory.add(attribute != null ? attribute : "?");
        valuesHistory.add(value != null ? value : "?");
    }

    // Efface tout l'historique (pour une nouvelle partie)
    public void clearHistory() {
        questionsHistory.clear();
        answersHistory.clear();
        attributesHistory.clear();
        valuesHistory.clear();
    }

    // Getters et Setters
    public Long getCelebrityId() { return celebrityId; }
    public void setCelebrityId(Long v) { this.celebrityId = v; }
    public Long getPlayerId() { return playerId; }
    public void setPlayerId(Long v) { this.playerId = v; }
    public String getPlayerName() { return playerName; }
    public void setPlayerName(String v) { this.playerName = v; }
    public int getScore() { return score; }
    public void setScore(int v) { this.score = v; }
    public int getQuestionsLeft() { return questionsLeft; }
    public void setQuestionsLeft(int v) { this.questionsLeft = v; }
    public long getTimeLeftSeconds() { return timeLeftSeconds; }
    public void setTimeLeftSeconds(long v) { this.timeLeftSeconds = v; }
    public String getLastQuestion() { return lastQuestion; }
    public void setLastQuestion(String v) { this.lastQuestion = v; }
    public String getLastDetectedAttribute() { return lastDetectedAttribute; }
    public void setLastDetectedAttribute(String v) { this.lastDetectedAttribute = v; }
    public String getLastDetectedValue() { return lastDetectedValue; }
    public void setLastDetectedValue(String v) { this.lastDetectedValue = v; }
    public String getLastAnswer() { return lastAnswer; }
    public void setLastAnswer(String v) { this.lastAnswer = v; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String v) { this.difficulty = v; }
    public int getLevel() { return level; }
    public void setLevel(int v) { this.level = v; }
    public Boolean getCanAsk() { return canAsk; }
    public void setCanAsk(Boolean v) { this.canAsk = v; }
    public List<String> getQuestionsHistory() { return questionsHistory; }
    public void setQuestionsHistory(List<String> q) { this.questionsHistory = q; }
    public List<String> getAnswersHistory() { return answersHistory; }
    public void setAnswersHistory(List<String> a) { this.answersHistory = a; }
    public List<String> getAttributesHistory() { return attributesHistory; }
    public void setAttributesHistory(List<String> a) { this.attributesHistory = a; }
    public List<String> getValuesHistory() { return valuesHistory; }
    public void setValuesHistory(List<String> v) { this.valuesHistory = v; }
}