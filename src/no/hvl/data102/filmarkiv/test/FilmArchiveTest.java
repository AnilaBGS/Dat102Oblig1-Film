package no.hvl.data102.filmarkiv.test;

import no.hvl.data102.filmarkiv.impl.Film;
import no.hvl.data102.filmarkiv.impl.FilmArchive;
import no.hvl.data102.filmarkiv.impl.Genre;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class FilmArchiveTest {

    private FilmArchive archive;

    @BeforeEach
    void setUp() {
        //Crate a new archive before the test
        archive = new FilmArchive(10);
    }

    @Test
    void testAddAndFindFilm() {

        //1. Create a film-objekt
        Film filmTest = new Film(101, "Christopher Nolan", "Inception", 2010, Genre.SCIFI, "Warner Bros");

        //2. Add the film to the archive
        archive.addFilm(filmTest);

        //3. Try to find the film with number 101
        Film found = archive.findFilm(101);

        //4. check that the is a film returned
        assertNotNull(found, "Film should be found in the archive");

        //5. check that the returned film is correct
        assertEquals("Inception", found.getTitle(), "The title should mach");
        assertEquals(101, found.getFilmNumber(), "The number should match");
    }

    @Test
    void testDeleteFilm() {
        //1. Add fil to archive
        Film f1 = new Film(1, "Buddy 1", "FF 1", 2020, Genre.ACTION, "Company 2");
        Film f2 = new Film(2, "Buddy 2", "FF 2", 2022, Genre.DRAMA, "Company 2");

        archive.addFilm(f1);
        archive.addFilm(f2);

        assertEquals(2, archive.count(), "Should have 2 film in archive before deletion");

        //2. Delete the first film
        boolean deleted = archive.deleteFilm(1);

        //3. Check return 'true' (deletion successful)
        assertTrue(deleted, "Delete should return true when film exits");

        //4. Check count is 1 now after deletion
        assertEquals(1, archive.count(), "Should hva 1 film after deletion");

        //5. Check film 1 can not be found in the archive anymore
        assertNull(archive.findFilm(1), "Film 1 should no longer be in the archive");
    }

    @Test
    void testExpand(){
        //1. Add 11 films to the archive (archive has capacity 10)
        for(int i = 1; i <= 15; i++){
            Film f = new Film(i, "Producer " + i, "Film " + i, 2020, Genre.DRAMA, "Company " + i);
            archive.addFilm(f);
        }

        //2. Check number in archive is actually 11
        assertEquals(15, archive.count(), "Should have 11 film after expansion");

        //3. Check that we find the last added film (nr 11)
        assertNotNull(archive.findFilm(11), "Film number 11 should be found");
    }
}