package com.guess.controller;

import com.guess.model.Celebrity;
import com.guess.model.Player;
import com.guess.service.GameService;
import com.guess.service.PlayerService;
import com.guess.session.GameSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;

import java.util.Collections;
import java.util.Map;

@Controller
public class GameController {

    private final GameService gameService;
    private final PlayerService playerService;

    public GameController(GameService gameService,
                          PlayerService playerService) {
        this.gameService = gameService;
        this.playerService = playerService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/start")
    public String startGame(@RequestParam String playerName,
                            HttpSession httpSession) {
        int maxLevel = playerService.getMaxLevel(playerName);
        Player player = playerService.getOrCreate(playerName);

        GameSession session = new GameSession();
        session.setPlayerName(playerName);
        session.setPlayerId(player.getId());
        session.setScore(0);
        session.setCanAsk(Boolean.TRUE);
        session.clearHistory();
        switch (maxLevel) {
            case 2:
                session.setLevel(2);
                session.setDifficulty("medium");
                session.setQuestionsLeft(5);
                session.setTimeLeftSeconds(300);
                break;
            case 3:
                session.setLevel(3);
                session.setDifficulty("hard");
                session.setQuestionsLeft(3);
                session.setTimeLeftSeconds(180);
                break;
            default:
                session.setLevel(1);
                session.setDifficulty("easy");
                session.setQuestionsLeft(9);
                session.setTimeLeftSeconds(540);
                break;
        }

        Celebrity celebrity = gameService.getRandomCelebrity();
        if (celebrity == null) return "redirect:/";
        session.setCelebrityId(celebrity.getId());

        httpSession.setAttribute("gameSession", session);
        return "redirect:/game";
    }

    @GetMapping("/game")
    public String game(HttpSession httpSession, Model model) {
        GameSession session =
                (GameSession) httpSession.getAttribute("gameSession");
        if (session == null) return "redirect:/";
        Celebrity celebrity =
                gameService.getCelebrityById(session.getCelebrityId());
        model.addAttribute("gameSession", session);

        model.addAttribute("celebrity", celebrity);
        return "game";
    }

    @PostMapping("/ask")
    public String ask(@RequestParam String question,
                      HttpSession httpSession) {
        GameSession session =
                (GameSession) httpSession.getAttribute("gameSession");
        if (session == null) return "redirect:/";
        if (Boolean.FALSE.equals(session.getCanAsk()))
            return "redirect:/game";
        gameService.processQuestion(session, question);
        httpSession.setAttribute("gameSession", session);
        return "redirect:/game";
    }

    @PostMapping("/guess")
    public String guess(@RequestParam String guess,
                        HttpSession httpSession) {
        GameSession session =
                (GameSession) httpSession.getAttribute("gameSession");
        if (session == null) return "redirect:/";

        boolean correct = gameService.checkGuess(session, guess);
        session.setLastAnswer(correct ? "WIN" : "LOSE");
        playerService.updateStats(
                session.getPlayerName(), correct,
                session.getScore(), session.getLevel()
        );
        httpSession.setAttribute("gameSession", session);
        return "redirect:/result";
    }

    @GetMapping("/result")
    public String result(HttpSession httpSession, Model model) {
        GameSession session =
                (GameSession) httpSession.getAttribute("gameSession");
        if (session == null) return "redirect:/";
        Celebrity celebrity =
                gameService.getCelebrityById(session.getCelebrityId());
        model.addAttribute("gameSession", session);
        model.addAttribute("celebrity", celebrity);
        return "result";
    }

    @PostMapping("/save")
    public String save(HttpSession httpSession) {
        GameSession session =
                (GameSession) httpSession.getAttribute("gameSession");
        if (session != null) gameService.saveGame(session);
        return "redirect:/";
    }

    @PostMapping("/updateTime")
    @ResponseBody
    public String updateTime(@RequestParam long timeLeft,
                             HttpSession httpSession) {
        GameSession session =
                (GameSession) httpSession.getAttribute("gameSession");
        if (session != null) {
            session.setTimeLeftSeconds(timeLeft);
            httpSession.setAttribute("gameSession", session);
        }
        return "ok";
    }

    @GetMapping("/playerLevel")
    @ResponseBody
    public Map<String, Integer> playerLevel(
            @RequestParam String name) {
        return Collections.singletonMap("maxLevel",
                playerService.getMaxLevel(name));
    }
}