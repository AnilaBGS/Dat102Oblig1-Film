package no.hvl.data102.filmarkiv.ui;

import no.hvl.data102.filmarkiv.adt.FilmArchiveADT;
import no.hvl.data102.filmarkiv.impl.Film;
import no.hvl.data102.filmarkiv.impl.Genre;

import java.util.Scanner;

public class FileArchiveUI {

    // 1. Loads a new movie from the user
    public Film readFilm(Scanner sc){
        System.out.println("--- Register New Film ---");
        int nr = readInt(sc, "Film number: ");

        System.out.print("Producer: ");
        String producer = sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        int year = readInt(sc, "Release year: ");

        System.out.print("Genre: ACTION, DRAMA, SCIFI, ect.): ");
        String genreStr = sc.nextLine().toUpperCase();
        Genre genre = Genre.findGenre(genreStr);

        System.out.print("Film Company: ");
        String company = sc.nextLine();

        return new Film(nr, producer, title, year, genre, company);
    }

    // 2. Prints details about a single movie
    public void showFilm(Film film){
        if(film != null){
            System.out.println(film.toString());
        }
    }

    //3. Goes through the archive and prints all movies that contain a text in the title
    public void printFilmByTitle(FilmArchiveADT archive, String partOfTitle){
        Film[] matchingFilms = archive.searchTitle(partOfTitle);
        for(Film f : matchingFilms){
            showFilm(f);
        }
    }

    // 4. Goes through the archive and prints all movies from a specific producer
    public void printFilmByDirector(FilmArchiveADT archive, String partOfProducer){
        Film[] matchingFilms = archive.searchDirector(partOfProducer);
        for(Film f : matchingFilms){
            showFilm(f);
        }
    }

    // 5. Prints statistics (number of movies in total and per genre)
    public void printStatistics(FilmArchiveADT archive) {
        System.out.println("Total film in archive: " + archive.count());
        for(Genre g : Genre.values()){
            System.out.println(g + ": " + archive.countGenre(g));
        }
    }

    private int readInt(Scanner sc, String message){
        while(true){
            System.out.println(message);
            try{
                return Integer.parseInt(sc.nextLine());
            } catch(NumberFormatException e){
                System.out.println("Invalid input, please enter a number");
            }
        }
    }
}
