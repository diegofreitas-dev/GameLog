package com.Diego.game_backlog_manager.dto;

import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.Genre;

import java.util.List;

public record GenreRequestDTO(
        Long id,
        String title,
        String description,
        List<Long> gamesIds
) {
    public GenreRequestDTO(Genre genre) {
        this(
                genre.getId(),
                genre.getTitle(),
                genre.getDescription(),
                genre.getGames().stream().map(Game::getId).toList()
        );
    }
}
