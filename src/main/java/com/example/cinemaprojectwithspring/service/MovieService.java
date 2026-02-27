package com.example.cinemaprojectwithspring.service;

import com.example.cinemaprojectwithspring.entity.Movie;
import com.example.cinemaprojectwithspring.mapper.MovieMapper;
import com.example.cinemaprojectwithspring.model.request.MovieRequestDTO;
import com.example.cinemaprojectwithspring.model.response.MovieResponseDTO;
import com.example.cinemaprojectwithspring.repository.MovieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

public interface MovieService {

    MovieResponseDTO createMovie(MovieRequestDTO requestDTO);

    Page<MovieResponseDTO> getAllMovies(Pageable pageable);

    MovieResponseDTO getMovieById(Long id);

     void deleteMovieById(Long id);

    MovieResponseDTO update(Long id, MovieRequestDTO movieRequestDTO);

}
