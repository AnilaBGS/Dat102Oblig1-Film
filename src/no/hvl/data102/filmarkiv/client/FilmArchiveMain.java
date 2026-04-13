package no.hvl.data102.filmarkiv.client;

import no.hvl.data102.filmarkiv.adt.FilmArchiveADT;
import no.hvl.data102.filmarkiv.impl.FilmArchive;

public class FilmArchiveMain {
  public static void main(String[] args){
      //1. Create an archive with space for e.g. 100 movies
      FilmArchiveADT archive = new FilmArchive(10);

      //2. Create the menu and send with the archive
        Menu menu = new Menu(archive);

      // 3. Start the program
      menu.start();
  }
}
