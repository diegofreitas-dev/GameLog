package com.Diego.game_backlog_manager.dto;

import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.Genre;

import java.util.List;

public record GenreResponseDTO(
        Long id,
        String title,
        String description,
        List<String> games
) {
    public GenreResponseDTO(Genre genre) {
        this(
                genre.getId(),
                genre.getTitle(),
                genre.getDescription(),
                genre.getGames().stream().map(Game::getTitle).toList()
        );
    }
}
