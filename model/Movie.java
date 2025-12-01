package com.codegnan.model;
public class Movie {
 private int id;
 private String title;
 private String director;
 private String genre;
 private int year;
 private double rating;

 public Movie() {}

 public Movie(int id, String title, String director, String genre, int year, double rating) {
     this.id = id;
     this.title = title;
     this.director = director;
     this.genre = genre;
     this.year = year;
     this.rating = rating;
 }

 public int getId() { return id; }
 public void setId(int id) { this.id = id; }

 public String getTitle() { return title; }
 public void setTitle(String title) { this.title = title; }

 public String getDirector() { return director; }
 public void setDirector(String director) { this.director = director; }

 public String getGenre() { return genre; }
 public void setGenre(String genre) { this.genre = genre; }

 public int getYear() { return year; }
 public void setYear(int year) { this.year = year; }

 public double getRating() { return rating; }
 public void setRating(double rating) { this.rating = rating; }

 @Override
 public String toString() {
     return "Movie [id=" + id + ", title=" + title + ", director=" + director +
            ", genre=" + genre + ", year=" + year + ", rating=" + rating + "]";
 }
}
