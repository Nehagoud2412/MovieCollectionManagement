package com.codegnan.service;


import java.util.List;
import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;

public interface MovieService {
 void addMovie(Movie movie);
 List<Movie> getAllMovies();
 Movie getMovieById(int id) throws MovieNotFoundException;
 Movie updateMovie(Movie movie) throws MovieNotFoundException;
 void deleteMovie(int id) throws MovieNotFoundException;
}
