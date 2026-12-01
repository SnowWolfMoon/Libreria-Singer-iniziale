package user_music_library;

import singer_card.*;
import java.util.HashMap;
import java.util.Scanner;

public class utenti {

    private HashMap<String,SingerServe> utenti = new HashMap<>();

    public void addUser(String nome) {
        utenti.put(nome, new SingerServe());
    }

    public void addUser(Scanner sc) {
        System.out.println("Inserisci il nome dell'utente: ");
        String nome = sc.nextLine();
        if (utenti.containsKey(nome)) {
            System.out.println("Utente già esistente");
        } else {
            utenti.put(nome, new SingerServe());
        }
    }

    public void printUsers() {
        System.out.println("tutti utenti:");
        for (String nome : utenti.keySet()) {
            System.out.printf("utente:|%10s|%n",nome);
        }
    }

    public SingerServe selectUser(Scanner sc) {
        printUsers();
        System.out.println("Inserisci il nome dell'utente: ");
        String nome = sc.nextLine();
        if (utenti.containsKey(nome)) {
            System.out.println("Utente esistente");
            return utenti.get(nome);
        } else {
            System.out.println("Utente non esistente");
            return null;
        }

    }



}
