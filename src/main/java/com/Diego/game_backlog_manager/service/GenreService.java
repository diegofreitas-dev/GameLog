package com.Diego.game_backlog_manager.service;

import com.Diego.game_backlog_manager.dto.GenreRequestDTO;
import com.Diego.game_backlog_manager.dto.GenreResponseDTO;
import com.Diego.game_backlog_manager.exception.NoGenreFoundException;
import com.Diego.game_backlog_manager.model.Game;
import com.Diego.game_backlog_manager.model.Genre;
import com.Diego.game_backlog_manager.repository.GameRepository;
import com.Diego.game_backlog_manager.repository.GenreRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;
    @Autowired
    private GameRepository gameRepository;

    public List<GenreResponseDTO> getGenres() {
        List<Genre> genres = genreRepository.findAll();

        return genres.stream()
                .map(GenreResponseDTO::new)
                .toList();
    }

    public GenreResponseDTO getGenreById(Long id) {
        Genre genre = searchGenre(id);
        return new GenreResponseDTO(genre);
    }

    @Transactional
    public GenreResponseDTO addGenre(GenreRequestDTO genreDTO) {
        Genre genre = new Genre();
        genre.setTitle(genreDTO.title());
        genre.setDescription(genreDTO.description());

        List<Game> games = gameRepository.findAllById(genreDTO.gamesIds());
        genre.setGames(new HashSet<>(games));

        Genre savedGenre = genreRepository.save(genre);
        return new GenreResponseDTO(savedGenre);
    }

    @Transactional
    public GenreResponseDTO updateTitle(Long id, String newTitle) {
        Genre genre = searchGenre(id);
        genre.setTitle(newTitle);

        Genre savedGenre = genreRepository.save(genre);
        return new GenreResponseDTO(savedGenre);
    }

    @Transactional
    public void deleteGenre(Long id) {
        Genre genre = searchGenre(id);
        genreRepository.delete(genre);
    }

    private Genre searchGenre(Long id) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new NoGenreFoundException("Genre not found"));

        return genre;
    }
}
