package com.Diego.game_backlog_manager.dto;

import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.GameStatus;
import com.Diego.game_backlog_manager.model.Genre;

import java.time.LocalDate;
import java.util.List;

public record GameRequestDTO(
        Long id,
        String title,
        LocalDate purchaseDate,
        LocalDate completionDate,
        Double hoursPlayed,
        GameStatus status,
        Long plataformId,
        List<Long> genresId
) {
    public GameRequestDTO(Game game) {
        this(
                game.getId(),
                game.getTitle(),
                game.getPurchaseDate(),
                game.getCompletionDate(),
                game.getHoursPlayed(),
                game.getStatus(),
                game.getPlataform() != null ? game.getPlataform().getId() : null,
                game.getGenres().stream().map(Genre::getId).toList()
        );
    }
}
