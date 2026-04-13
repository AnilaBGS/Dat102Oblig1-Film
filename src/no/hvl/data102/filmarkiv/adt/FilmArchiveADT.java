package no.hvl.data102.filmarkiv.adt;

import no.hvl.data102.filmarkiv.impl.Film;
import no.hvl.data102.filmarkiv.impl.Genre;

public interface FilmArchiveADT {

    /**
     * Retrieves a film with a given number from the archive
     * @param nr the number og the film to retrieve
     * @return teh film with the given number, or null if not found
     */
    Film findFilm(int nr);

    /**
     * Adds a new film to the archive
     * @param newFilm the film to be added
     */
    void addFilm(Film newFilm);

    /**
     * Deletes a film with a given number
     * @param filmNr the number of the film to delete
     * @retrun true if the film was deleted, false otherwise
     */
    boolean deleteFilm(int filmNr);

    /**
     * Searches for films containing a given substring in the title
     * @param subString the substring to search for
     * @return an array of fils matching the search
     */
    Film[] searchTitle(String subString);

    /**
     * Searches for films containing a given substring in the producer's name
     * @param subString the substring to search for
     * @return the number of films in that genre
     */
    Film[] searchDirector (String subString);

    /**
     * Counts the number of films of a specific genre
     * @param genre the genre to count
     * @retun the number of films in that genre
     */
    int countGenre(Genre genre);

    /**
     * @return the total number of films in the archive
     */
    int count();
}