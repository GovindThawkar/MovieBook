package com.example.moviebook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviebook.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
