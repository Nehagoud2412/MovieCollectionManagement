package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;
import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;

public class MovieDaoImpl implements MovieDao {
 private List<Movie> movieList = new ArrayList<>();

 @Override
 public void save(Movie movie) {
     movieList.add(movie);
 }

 @Override
 public List<Movie> findAll() {
     return movieList;
 }

 @Override
 public Movie findById(int id) throws MovieNotFoundException {
     for (Movie m : movieList) {
         if (m.getId() == id) return m;
     }
     throw new MovieNotFoundException("Movie with id: " + id + " not found");
 }

 @Override
 public Movie update(Movie movie) throws MovieNotFoundException {
     for (int i = 0; i < movieList.size(); i++) {
         if (movieList.get(i).getId() == movie.getId()) {
             movieList.set(i, movie);
             return movie;
         }
     }
     throw new MovieNotFoundException("Movie with id: " + movie.getId() + " not found. Update failed.");
 }

 @Override
 public void deleteById(int id) throws MovieNotFoundException {
     for (int i = 0; i < movieList.size(); i++) {
         if (movieList.get(i).getId() == id) {
             movieList.remove(i);
             return;
         }
     }
     throw new MovieNotFoundException("Movie with id: " + id + " not found. Delete failed.");
 }
}
