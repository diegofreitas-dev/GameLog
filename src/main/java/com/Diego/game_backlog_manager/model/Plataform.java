package com.Diego.game_backlog_manager.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_plataforms")
@Getter
@Setter
public class Plataform {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 50)
    private String store;

    public Plataform() {}

    public Plataform(Long id, String name, String store) {
        this.id = id;
        this.name = name;
        this.store = store;
    }
}
