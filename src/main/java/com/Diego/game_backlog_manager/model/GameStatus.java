package com.Diego.game_backlog_manager.model;

import com.Diego.game_backlog_manager.exception.InvalidStatusException;

import java.util.Arrays;

public enum GameStatus {
    NOT_STARTED,
    STARTED,
    COMPLETED,
    ABANDONED;

    public static GameStatus fromString(String value) {
        return Arrays.stream(GameStatus.values())
                .filter(status -> status.toString().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new InvalidStatusException("This status not exist"));
    }
}
