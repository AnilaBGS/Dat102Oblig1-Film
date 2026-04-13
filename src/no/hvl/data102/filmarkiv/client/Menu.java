package no.hvl.data102.filmarkiv.client;

import no.hvl.data102.filmarkiv.adt.FilmArchiveADT;
import no.hvl.data102.filmarkiv.impl.Film;
import no.hvl.data102.filmarkiv.ui.FileArchiveUI;

import java.util.Scanner;

public class Menu {
    private FileArchiveUI ui;
    private FilmArchiveADT archive;

    public Menu(FilmArchiveADT archive) {
        this.ui = new FileArchiveUI();
        this.archive = archive;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Film Archive Menu ===");
            System.out.println("1. Add a new film");
            System.out.println("2. Search fpr film by title");
            System.out.println("3. Search for film by director");
            System.out.println("4. Show statistics");
            System.out.println("5.  Search for film by film number");
            System.out.println("6. Show films in archive");
            System.out.println("7. Delete a film");
            System.out.println("0. Exit");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    Film newFilm = ui.readFilm(sc);
                    archive.addFilm(newFilm);
                    System.out.println("Film added to the archive");
                    break;
                case "2":
                    System.out.println("Enter title (or part of it): ");
                    String titlePart = sc.nextLine();
                    ui.printFilmByTitle(archive, titlePart);
                    break;
                case "3":
                    System.out.println("Enter director (or part of name): ");
                    String directorPart = sc.nextLine();
                    ui.printFilmByDirector(archive, directorPart);
                    break;
                case "4":
                    System.out.println("--- All Film in Archive ---");
                    ui.printStatistics(archive);
                    ui.printFilmByTitle(archive, "");
                    break;
                case "5":
                    System.out.println("Enter film number to find: ");
                    int findNr = Integer.parseInt(sc.nextLine());
                    Film foundFilm = archive.findFilm(findNr);
                    if (foundFilm != null) {
                        ui.showFilm(foundFilm);
                    } else {
                        System.out.println("No film with number " + findNr + " was found");
                    }
                    break;
                case "6":
                    System.out.println("--- Complete Archive List ---");
                    ui.printFilmByTitle(archive, "");
                    break;
                case "7":
                    System.out.println("Enter film number to delete: ");
                    int nr = Integer.parseInt(sc.nextLine());
                    boolean deleted = archive.deleteFilm(nr);
                    if (deleted) {
                        System.out.println("Film " + " was deleted");
                    } else {
                        System.out.println("Film " + nr + " not not found");
                    }
                    break;
                case "0":
                    System.out.println("Exiting film archive");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again");
            }
        }
    }
}
