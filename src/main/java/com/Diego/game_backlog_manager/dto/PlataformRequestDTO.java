package com.Diego.game_backlog_manager.dto;

import com.Diego.game_backlog_manager.model.Plataform;

public record PlataformRequestDTO(
        Long id,
        String name,
        String store
) {
    public PlataformRequestDTO(Plataform plataform) {
        this(
                plataform.getId(),
                plataform.getName(),
                plataform.getStore()
        );
    }
}
