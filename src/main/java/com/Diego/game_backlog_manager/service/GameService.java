package com.Diego.game_backlog_manager.service;

import com.Diego.game_backlog_manager.dto.GameRequestDTO;
import com.Diego.game_backlog_manager.dto.GameResponseDTO;
import com.Diego.game_backlog_manager.exception.NoGameFoundException;
import com.Diego.game_backlog_manager.exception.NoPlataformFoundException;
import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.GameStatus;
import com.Diego.game_backlog_manager.model.Genre;
import com.Diego.game_backlog_manager.model.Plataform;
import com.Diego.game_backlog_manager.repository.GameRepository;
import com.Diego.game_backlog_manager.repository.GenreRepository;
import com.Diego.game_backlog_manager.repository.PlataformRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PlataformRepository plataformRepository;

    @Autowired
    private GenreRepository genreRepository;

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


    @Transactional
    public GameResponseDTO addGame(GameRequestDTO gameDTO) {
        Game game = new Game();
        game.setTitle(gameDTO.title());
        game.setPurchaseDate(gameDTO.purchaseDate());
        game.setCompletionDate(gameDTO.completionDate());
        game.setHoursPlayed(gameDTO.hoursPlayed());
        game.setStatus(gameDTO.status());

        Plataform plataform = plataformRepository.findById(gameDTO.plataformId())
                        .orElseThrow(() -> new NoPlataformFoundException("Plataform not found"));
        game.setPlataform(plataform);

        List<Genre> genres = genreRepository.findAllById(gameDTO.genresId());
        game.setGenres(new HashSet<>(genres));

        Game savedGame = gameRepository.save(game);
        return new GameResponseDTO(savedGame);
    }

    @Transactional
    public void deleteGame(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new NoGameFoundException("Game not found"));

        gameRepository.delete(game);
    }
}
