package com.Diego.game_backlog_manager.service;

import com.Diego.game_backlog_manager.dto.PlataformRequestDTO;
import com.Diego.game_backlog_manager.dto.PlataformResponseDTO;
import com.Diego.game_backlog_manager.exception.NoPlataformFoundException;
import com.Diego.game_backlog_manager.model.Plataform;
import com.Diego.game_backlog_manager.repository.PlataformRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlataformService {

    @Autowired
    private PlataformRepository plataformRepository;

    public List<PlataformResponseDTO> getPlataforms() {
        List<Plataform> plataforms = plataformRepository.findAll();

        return plataforms.stream()
                .map(PlataformResponseDTO::new)
                .toList();
    }

    public PlataformResponseDTO getPlataformById(Long id) {
        Plataform plataform = searchPlataform(id);

        return new PlataformResponseDTO(plataform);
    }

    @Transactional
    public PlataformResponseDTO addPlataform(PlataformRequestDTO plataformDTO) {
        Plataform plataform = new Plataform();
        plataform.setName(plataformDTO.name());
        plataform.setStore(plataformDTO.store());

        Plataform savedPlataform = plataformRepository.save(plataform);
        return new PlataformResponseDTO(savedPlataform);
    }

    @Transactional
    public PlataformResponseDTO updatePlataformName(Long id, String newName) {
        Plataform plataform = searchPlataform(id);

        plataform.setName(newName);
        Plataform savedPlataform = plataformRepository.save(plataform);
        return new PlataformResponseDTO(savedPlataform);
    }

    @Transactional
    public void deletePlataform(Long id) {
        Plataform plataform = searchPlataform(id);
        plataformRepository.delete(plataform);
    }

    private Plataform searchPlataform(Long id) {
        Plataform plataform = plataformRepository.findById(id)
                .orElseThrow(() -> new NoPlataformFoundException("Plataform not found"));
        return plataform;
    }
}
