package no.hvl.data102.filmarkiv.impl;

import no.hvl.data102.filmarkiv.adt.FilmArchiveADT;

public class FilmArchive  implements FilmArchiveADT {
    private Film[] films;
    private int totalCount;

    public FilmArchive(int capacity){
        films = new Film[capacity];
        totalCount = 0;
    }

    @Override
    public Film findFilm(int nr) {
        for(int i = 0; i < totalCount; i++){
            if(films[i].getFilmNumber() == nr){
                return films[i];
            }
        }
        return null;
    }

    @Override
    public void addFilm(Film newFilm) {
        if(totalCount == films.length){
            expand();
        }
        films[totalCount] = newFilm;
        totalCount++;
    }

    private void expand(){
        Film[] newTable = new Film[films.length * 2];
        for(int i = 0; i < films.length; i++){
            newTable[i] = films[i];
        }
        films = newTable;
    }

    @Override
    public boolean deleteFilm(int filmNr) {
        for(int i = 0; i < totalCount; i++){
            if(films[i].getFilmNumber() == filmNr){
                films[i] = films[totalCount -1];
                films[totalCount - 1] = null;
                totalCount--;
                return true;
            }
        }
        return false;
    }

    @Override
    public Film[] searchTitle(String subString) {
        Film[] matches = new Film[totalCount];
        int count = 0;
        for(int i = 0; i < totalCount; i++){
            if(films[i].getTitle().toLowerCase().contains((subString.toLowerCase()))){
                matches[count] = films[i];
                count++;
            }
        }
        return trimTab(matches, count);
    }

    private Film[] trimTab(Film[] tab, int n){
        Film[] trimmed = new Film[n];
        for(int i = 0; i < n; i++){
            trimmed[i] = tab[i];
        }
        return trimmed;
    }

    @Override
    public Film[] searchDirector (String subString) {
        Film[] matches = new Film[totalCount];
        int count = 0;
        for(int i = 0; i < totalCount; i++){
            if(films[i].getDirector().toLowerCase().contains((subString.toLowerCase()))){
                matches[count] = films[i];
                count++;
            }
        }
        return trimTab(matches, count);
    }

    @Override
    public int countGenre(Genre genre) {
        int count = 0;
        for(int i = 0; i < totalCount; i++){
            if(films[i].getGenre() == genre){
                count++;
            }
        }
        return count;
    }

    @Override
    public int count() {

        return totalCount;
    }
}
