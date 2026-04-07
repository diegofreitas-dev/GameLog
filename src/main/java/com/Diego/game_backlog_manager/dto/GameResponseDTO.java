package com.Diego.game_backlog_manager.dto;

import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.GameStatus;
import com.Diego.game_backlog_manager.model.Genre;

import java.time.LocalDate;
import java.util.List;

public record GameResponseDTO(
        Long id,
        String title,
        LocalDate purchaseDate,
        LocalDate completionDate,
        Double hoursPlayed,
        GameStatus status,
        String plataform,
        List<String> genres
) {
    public GameResponseDTO(Game game) {
        this(
                game.getId(),
                game.getTitle(),
                game.getPurchaseDate(),
                game.getCompletionDate(),
                game.getHoursPlayed(),
                game.getStatus(),
                game.getPlataform() != null ? game.getPlataform().getName() : null,
                game.getGenres().stream().map(Genre::getTitle).toList()
        );
    }
}
