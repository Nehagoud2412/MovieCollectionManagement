package com.codegnan.app;

import java.util.List;
import java.util.Scanner;
import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;
import com.codegnan.service.MovieService;
import com.codegnan.service.MovieServiceImpl;

public class Main {
 private static MovieService service = new MovieServiceImpl();
 private static Scanner sc = new Scanner(System.in);

 public static void main(String[] args) {
     seedData();
     boolean running = true;
     while (running) {
         printMenu();
         int choice = readInt("Choose option: ");
         try {
             switch (choice) {
                 case 1: addMovieFlow(); break;
                 case 2: listAllFlow(); break;
                 case 3: findByIdFlow(); break;
                 case 4: updateFlow(); break;
                 case 5: deleteFlow(); break;
                 case 0: running = false; System.out.println("Exiting. Goodbye!"); break;
                 default: System.out.println("Invalid option. Try again.");
             }
         } catch (MovieNotFoundException ex) {
             System.out.println("Error: " + ex.getMessage());
         }
         System.out.println();
     }
     sc.close();
 }

 private static void seedData() {
     service.addMovie(new Movie(1, "The Shawshank Redemption", "Frank Darabont", "Drama", 1994, 9.3));
     service.addMovie(new Movie(2, "The Godfather", "Francis Ford Coppola", "Crime", 1972, 9.2));
     service.addMovie(new Movie(3, "Inception", "Christopher Nolan", "Sci-Fi", 2010, 8.8));
 }

 private static void printMenu() {
     System.out.println("--- Movie Collection Management ---");
     System.out.println("1. Add Movie");
     System.out.println("2. List All Movies");
     System.out.println("3. Find Movie by ID");
     System.out.println("4. Update Movie");
     System.out.println("5. Delete Movie");
     System.out.println("0. Exit");
 }

 private static void addMovieFlow() {
     System.out.println("-- Add Movie --");
     int id = readInt("ID: ");
     String title = readString("Title: ");
     String director = readString("Director: ");
     String genre = readString("Genre: ");
     int year = readInt("Year: ");
     double rating = readDouble("Rating (0.0 - 10.0): ");
     Movie m = new Movie(id, title, director, genre, year, rating);
     service.addMovie(m);
     System.out.println("Movie added successfully.");
 }

 private static void listAllFlow() {
     System.out.println("-- All Movies --");
     List<Movie> movies = service.getAllMovies();
     if (movies.isEmpty()) {
         System.out.println("No movies found.");
         return;
     }
     for (Movie m : movies) System.out.println(m);
 }

 private static void findByIdFlow() throws MovieNotFoundException {
     System.out.println("-- Find Movie by ID --");
     int id = readInt("ID: ");
     Movie m = service.getMovieById(id);
     System.out.println(m);
 }

 private static void updateFlow() throws MovieNotFoundException {
     System.out.println("-- Update Movie --");
     int id = readInt("ID of movie to update: ");
     Movie existing = service.getMovieById(id);
     System.out.println("Current: " + existing);
     String title = readString("New Title (leave blank to keep): ");
     String director = readString("New Director (leave blank to keep): ");
     String genre = readString("New Genre (leave blank to keep): ");
     String yearStr = readString("New Year (leave blank to keep): ");
     String ratingStr = readString("New Rating (leave blank to keep): ");

     if (!title.isEmpty()) existing.setTitle(title);
     if (!director.isEmpty()) existing.setDirector(director);
     if (!genre.isEmpty()) existing.setGenre(genre);
     if (!yearStr.isEmpty()) existing.setYear(Integer.parseInt(yearStr));
     if (!ratingStr.isEmpty()) existing.setRating(Double.parseDouble(ratingStr));

     service.updateMovie(existing);
     System.out.println("Movie updated successfully.");
 }

 private static void deleteFlow() throws MovieNotFoundException {
     System.out.println("-- Delete Movie --");
     int id = readInt("ID: ");
     service.deleteMovie(id);
     System.out.println("Movie deleted successfully.");
 }

 private static int readInt(String prompt) {
     System.out.print(prompt);
     while (!sc.hasNextInt()) {
         sc.next();
         System.out.print("Please enter a valid integer. " + prompt);
     }
     int val = sc.nextInt();
     sc.nextLine();
     return val;
 }

 private static double readDouble(String prompt) {
     System.out.print(prompt);
     while (!sc.hasNextDouble()) {
         sc.next();
         System.out.print("Please enter a valid number. " + prompt);
     }
     double val = sc.nextDouble();
     sc.nextLine();
     return val;
 }

 private static String readString(String prompt) {
     System.out.print(prompt);
     return sc.nextLine().trim();
 }
}
