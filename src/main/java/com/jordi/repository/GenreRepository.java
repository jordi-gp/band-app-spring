package com.jordi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jordi.model.Genre;

public interface GenreRepository extends JpaRepository<Genre, Integer> {

}
