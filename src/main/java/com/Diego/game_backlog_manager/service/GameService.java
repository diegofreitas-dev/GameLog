package com.Diego.game_backlog_manager.service;

import com.Diego.game_backlog_manager.dto.GameResponseDTO;
import com.Diego.game_backlog_manager.exception.NoGameFoundException;
import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.GameStatus;
import com.Diego.game_backlog_manager.model.Plataform;
import com.Diego.game_backlog_manager.repository.GameRepository;
import com.Diego.game_backlog_manager.repository.PlataformRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PlataformRepository plataformRepository;

    public List<GameResponseDTO> getGames() {
        List<Game> games = gameRepository.findAll();

        return games.stream()
                .map(GameResponseDTO::new)
                .toList();
    }

    public GameResponseDTO getGameById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new NoGameFoundException("Game not found"));

        return new GameResponseDTO(game);
    }

    @Transactional
    public GameResponseDTO updateStatus(Long id, String newStatus) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new NoGameFoundException("Game not found"));

        game.setStatus(GameStatus.fromString(newStatus));
        Game updatedGame = gameRepository.save(game);

        return new GameResponseDTO(updatedGame);
    }

    /*
    @Transactional
    public GameResponseDTO addGame(GameResponseDTO gameDTO) {
        Game game = new Game();
        game.setTitle(gameDTO.title());
        game.setPurchaseDate(gameDTO.purchaseDate());
        game.setCompletionDate(gameDTO.completionDate());
        game.setHoursPlayed(gameDTO.hoursPlayed());
        game.setStatus(gameDTO.status());

        Plataform plataform = plataformRepository.findById(gameDTO.plataform())
    }
    */

    // criar o PlataformRequestDTO e outras classes requests para ficarem responsavel pela requisição
    // deixando as classes response apenas para mostrar dados


}
