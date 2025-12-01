package com.codegnan.dao;


import java.util.List;
import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;

public interface MovieDao {
 void save(Movie movie);
 List<Movie> findAll();
 Movie findById(int id) throws MovieNotFoundException;
 Movie update(Movie movie) throws MovieNotFoundException;
 void deleteById(int id) throws MovieNotFoundException;
}
