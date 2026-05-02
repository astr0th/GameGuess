package com.guess.service;

import com.guess.model.*;
import com.guess.repository.*;
import com.guess.session.GameSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class GameService {

    private final CelebrityRepository celebRepo;
    private final CelebrityAttributeRepository attrRepo;
    private final SavedGameRepository savedGameRepo;
    private final PlayerRepository playerRepo;

    private static final Map<String, String> ATTR_MAP =
            Map.ofEntries(
                    // hair
                    Map.entry("hair", "hair_color"),
                    Map.entry("haire", "hair_color"),
                    Map.entry("haired", "hair_color"),
                    Map.entry("Haire", "hair_color"),
                    Map.entry("Haired", "hair_color"),
                    // eyes
                    Map.entry("eye", "eye_color"),
                    Map.entry("Eye", "eye_color"),
                    Map.entry("eyes", "eye_color"),
                    Map.entry("Eyes", "eye_color"),
                    Map.entry("eyed", "eye_color"),
                    Map.entry("Eyed", "eye_color"),
                    // nationality
                    Map.entry("nationality", "nationality"),
                    Map.entry("Nationality", "nationality"),
                    Map.entry("nationaliti", "nationality"),
                    Map.entry("Nationaliti", "nationality"),
                    Map.entry("country", "nationality"),
                    Map.entry("from", "nationality"),
                    Map.entry("From", "nationality"),
                    Map.entry("american", "nationality"),
                    Map.entry("American", "nationality"),
                    Map.entry("french", "nationality"),
                    Map.entry("French", "nationality"),
                    Map.entry("frensh", "nationality"),
                    Map.entry("Frensh", "nationality"),
                    Map.entry("british", "nationality"),
                    Map.entry("British", "nationality"),
                    Map.entry("portuguese", "nationality"),
                    Map.entry("Portuguese", "nationality"),
                    Map.entry("argentinian", "nationality"),
                    Map.entry("Argentinian", "nationality"),
                    Map.entry("colombian", "nationality"),
                    Map.entry("Colombian", "nationality"),
                    Map.entry("chinese", "nationality"),
                    Map.entry("Chinese", "nationality"),
                    Map.entry("barbadian", "nationality"),
                    Map.entry("Barbadian", "nationality"),
                    Map.entry("swiss", "nationality"),
                    Map.entry("Swiss", "nationality"),
                    Map.entry("algerian", "nationality"),
                    Map.entry("Algerian", "nationality"),
                    // job
                    Map.entry("job", "job"),
                    Map.entry("Job", "job"),
                    Map.entry("profession", "job"),
                    Map.entry("Profession", "job"),
                    Map.entry("work", "job"),
                    Map.entry("Work", "job"),
                    Map.entry("actor", "job"),
                    Map.entry("Actor", "job"),
                    Map.entry("actress", "job"),
                    Map.entry("Actress", "job"),
                    Map.entry("singer", "job"),
                    Map.entry("Singer", "job"),
                    Map.entry("footballer", "job"),
                    Map.entry("Footballer", "job"),
                    Map.entry("entrepreneur", "job"),
                    Map.entry("Entrepreneur", "job"),
                    Map.entry("athlete", "job"),
                    Map.entry("Athlete", "job"),
                    Map.entry("musician", "job"),
                    Map.entry("Musician", "job"),
                    Map.entry("artist", "job"),
                    Map.entry("Artist", "job"),
                    // gender
                    Map.entry("gender", "gender"),
                    Map.entry("man", "gender"),
                    Map.entry("woman", "gender"),
                    Map.entry("male", "gender"),
                    Map.entry("female", "gender"),
                    Map.entry("girl", "gender"),
                    Map.entry("boy", "gender"),
                    // sport
                    Map.entry("sport", "sport"),
                    Map.entry("play", "sport"),
                    Map.entry("tennis", "sport"),
                    Map.entry("football", "sport"),
                    // music
                    Map.entry("music", "music_genre"),
                    Map.entry("genre", "music_genre"),
                    Map.entry("pop", "music_genre"),
                    Map.entry("rnb", "music_genre"),
                    Map.entry("hiphop", "music_genre"),
                    Map.entry("kabyle", "music_genre"),
                    // instrument
                    Map.entry("instrument", "instrument"),
                    Map.entry("guitar", "instrument"),
                    Map.entry("piano", "instrument"),
                    // married
                    Map.entry("married", "married"),
                    Map.entry("marriage", "married"),
                    Map.entry("wife", "married"),
                    Map.entry("husband", "married"),
                    // award
                    Map.entry("award", "award"),
                    Map.entry("won", "award"),
                    Map.entry("prize", "award"),
                    Map.entry("grammy", "award"),
                    Map.entry("oscar", "award"),
                    Map.entry("ballon", "award"),
                    // height
                    Map.entry("height", "height"),
                    Map.entry("tall", "height"),
                    Map.entry("short", "height"),
                    // skin
                    Map.entry("skin", "skin_color"),
                    Map.entry("skinned", "skin_color"),
                    Map.entry("complexion", "skin_color"),
                    // hair type
                    Map.entry("hairtype", "hair_type"),
                    Map.entry("curly", "hair_type"),
                    Map.entry("straight", "hair_type"),
                    Map.entry("wavy", "hair_type")
            );

    private static final Set<String> STOP_WORDS = Set.of(
            "is","his","her","does","he","she","the","a","an",
            "are","was","did","have","has","this","that","their",
            "do","of","in","with","and","or","not","yes","no",
            "celebrity","person","someone"
    );

    public GameService(CelebrityRepository celebRepo,
                       CelebrityAttributeRepository attrRepo,
                       SavedGameRepository savedGameRepo,
                       PlayerRepository playerRepo) {
        this.celebRepo = celebRepo;
        this.attrRepo = attrRepo;
        this.savedGameRepo = savedGameRepo;
        this.playerRepo = playerRepo;
    }

    public Celebrity getRandomCelebrity() {
        Celebrity c = celebRepo.findRandom();
        if (c == null) {
            List<Celebrity> all = celebRepo.findAll();
            if (!all.isEmpty()) return all.get(0);
        }
        return c;
    }

    public Celebrity getCelebrityById(Long id) {
        return celebRepo.findById(id).orElse(null);
    }

    public String processQuestion(GameSession session, String question) {
        String clean = question.toLowerCase()
                .replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\s+", " ")
                .trim();
        String[] words = clean.split(" ");

        String attribute = null;
        String value = null;
        String answer = null;

        // Cherche l'attribut ET la valeur en même temps
        for (String w : words) {
            if (ATTR_MAP.containsKey(w)) {
                String mappedAttr = ATTR_MAP.get(w);
                if (attribute == null) {
                    attribute = mappedAttr;
                    if (isDirectValue(w)) {
                        value = w;
                    }
                }
            }
        }

        // Cherche la valeur parmi les autres mots
        for (String w : words) {
            if (!STOP_WORDS.contains(w)
                    && !w.isEmpty()
                    && !ATTR_MAP.containsKey(w)) {
                value = w;
            }
            if (isDirectValue(w) && attribute != null) {
                value = w;
            }
        }

        session.setLastQuestion(question);
        session.setLastDetectedAttribute(attribute);
        session.setLastDetectedValue(value);

        if (attribute == null || value == null) {
            answer = "INVALID";
            session.setLastAnswer(answer);
            // Ajoute à l'historique même pour les questions invalides
            session.addToHistory(question, answer, attribute, value);
            return answer;
        }

        Celebrity c = getCelebrityById(session.getCelebrityId());
        if (c == null) {
            answer = "INVALID";
            session.setLastAnswer(answer);
            session.addToHistory(question, answer, attribute, value);
            return answer;
        }

        Optional<CelebrityAttribute> attr =
                attrRepo.findByCelebrityAndAttributeName(c, attribute);

        if (attr.isEmpty()) {
            answer = "UNKNOWN";
            session.setLastAnswer(answer);
            session.addToHistory(question, answer, attribute, value);
            return answer;
        }

        session.setQuestionsLeft(session.getQuestionsLeft() - 1);
        if (session.getQuestionsLeft() <= 0)
            session.setCanAsk(Boolean.FALSE);

        if (attr.get().getAttrValue().equalsIgnoreCase(value)) {
            session.setScore(session.getScore() + 2);
            answer = "YES";
            session.setLastAnswer(answer);
        } else {
            session.setScore(session.getScore() - 1);
            answer = "NO";
            session.setLastAnswer(answer);
        }

        // Ajoute la question et la réponse à l'historique
        session.addToHistory(question, answer, attribute, value);

        return answer;
    }

    // Mots qui sont à la fois clé d'attribut ET valeur
    private boolean isDirectValue(String word) {
        Set<String> directValues = Set.of(
                "singer","actor","actress","footballer","entrepreneur",
                "athlete","musician","artist","male","female","man","woman",
                "tall","short","curly","straight","wavy","pop","rnb",
                "hiphop","kabyle","guitar","piano","tennis","football",
                "american","french","british","portuguese","argentinian",
                "colombian","chinese","barbadian","swiss","algerian",
                "grammy","oscar"
        );
        return directValues.contains(word);
    }

    public boolean checkGuess(GameSession session, String guess) {
        Celebrity c = getCelebrityById(session.getCelebrityId());
        return c != null &&
                c.getName().equalsIgnoreCase(guess.trim());
    }

    @Transactional
    public void saveGame(GameSession session) {
        Optional<Player> p =
                playerRepo.findById(session.getPlayerId());
        if (p.isEmpty()) return;
        SavedGame sg = new SavedGame();
        sg.setPlayer(p.get());
        sg.setCelebrityId(session.getCelebrityId());
        sg.setScore(session.getScore());
        sg.setQuestionsLeft(session.getQuestionsLeft());
        sg.setTimeLeftSeconds(session.getTimeLeftSeconds());
        sg.setLevel(session.getLevel());
        sg.setSavedAt(LocalDateTime.now());
        savedGameRepo.save(sg);
    }

    public GameSession loadGame(Long saveId) {
        Optional<SavedGame> opt =
                savedGameRepo.findById(saveId);
        if (opt.isEmpty()) return null;
        SavedGame sg = opt.get();
        GameSession s = new GameSession();
        s.setPlayerName(sg.getPlayer().getUsername());
        s.setPlayerId(sg.getPlayer().getId());
        s.setCelebrityId(sg.getCelebrityId());
        s.setScore(sg.getScore());
        s.setQuestionsLeft(sg.getQuestionsLeft());
        s.setTimeLeftSeconds(sg.getTimeLeftSeconds());
        s.setLevel(sg.getLevel());
        s.setCanAsk(sg.getQuestionsLeft() > 0);
        return s;
    }
}