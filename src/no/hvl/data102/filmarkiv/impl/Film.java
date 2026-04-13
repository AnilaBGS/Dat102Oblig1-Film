package no.hvl.data102.filmarkiv.impl;

import java.util.Objects;

public class Film {

    private int filmNumber;
    private String director;
    private String title;
    private int releaseYear;
    private Genre genre;
    private String filmCompany;

    public Film(int filmNumber, String producer, String title, int releaseYear, Genre genre, String filmCompany) {
        this.filmNumber = filmNumber;
        this.director = producer;
        this.title = title;
        this.releaseYear = releaseYear;
        this.genre = genre;
        this.filmCompany = filmCompany;
    }

    public int getFilmNumber() {
        return filmNumber;
    }

    public void setFilmNumber(int filmNumber) {
        this.filmNumber = filmNumber;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getFilmCompany() {
        return filmCompany;
    }

    public void setFilmCompany(String filmCompany) {
        this.filmCompany = filmCompany;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Film film = (Film) o;
        return filmNumber == film.filmNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(filmNumber);
    }

    @Override
    public String toString() {
        return "Number: " + filmNumber + ", Title: " + title + ", Director: " + director +
                ", Year: " + releaseYear + ", Genre: " + genre + ", Company: " + filmCompany;
    }

}
