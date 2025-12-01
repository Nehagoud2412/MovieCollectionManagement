package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.MovieDao;
import com.codegnan.dao.MovieDaoImpl;
import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;

public class MovieServiceImpl implements MovieService {
 private MovieDao dao;

 public MovieServiceImpl() {
     this.dao = new MovieDaoImpl();
 }

 // constructor for dependency injection / testing
 public MovieServiceImpl(MovieDao dao) {
     this.dao = dao;
 }

 @Override
 public void addMovie(Movie movie) {
     dao.save(movie);
 }

 @Override
 public List<Movie> getAllMovies() {
     return dao.findAll();
 }

 @Override
 public Movie getMovieById(int id) throws MovieNotFoundException {
     return dao.findById(id);
 }

 @Override
 public Movie updateMovie(Movie movie) throws MovieNotFoundException {
     return dao.update(movie);
 }

 @Override
 public void deleteMovie(int id) throws MovieNotFoundException {
     dao.deleteById(id);
 }
}
