package com.Diego.game_backlog_manager.repository;

import com.Diego.game_backlog_manager.model.Plataform;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlataformRepository extends JpaRepository<Plataform, Long> {
}
