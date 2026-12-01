package singer_card;

import java.util.ArrayList;
import java.util.Scanner;

import singer_dati.*;

public class SingerServe {

    // Crea un ArrayList per memorizzare gli oggetti cantante.
    private ArrayList<Singer> singers = new ArrayList<>();

    public void addSinger(Scanner sc) {

        System.out.print(("inserisce il suo nome: "));
        String name = sc.nextLine();

        System.out.print(("è maschio o femina: "));
        String gender = sc.nextLine();

        System.out.print(("quanti anni ha ?: "));
        int age = sc.nextInt();
        sc.nextLine(); // Consuma il carattere di nuova riga rimasto nel buffer

        while (age < 0 || age > 120) {
            System.out.println("Età non valida. Inserisci un'età compresa tra 0 e 120: ");
            age = sc.nextInt();
            sc.nextLine(); // Consuma il carattere di nuova riga rimasto nel buffer
        }

        System.out.print(("quale canzone è tuo periferito: "));
        String song = sc.nextLine();

        // Crea un oggetto cantante utilizzando il costruttore della classe cantante.
        Singer singer = new Singer(name, gender, age, song);

        // Aggiungi il cantante all'ArrayList.
        singers.add(singer);

        System.out.println("Creato correttamente!");
    }

    // Crea un metodo per stampare le informazioni di tutti i cantanti
    // nell'ArrayList.
    public void printSingers() {
        for (Singer singer : singers) {
            System.out.printf("%s i suoi dati:\n", singer.getName());
            System.out.printf("Genere: %s\n", singer.getGender());
            System.out.printf("Età: %d\n", singer.getAge());
            System.out.printf("Canzone: %s\n", singer.getSong());
            System.out.println();
        }
    }

    public void printSingers(Scanner sc) {
        System.out.print(("inserisci il nome del cantante: "));
        String name = sc.nextLine();

        for (Singer singer : singers) {
            if (singer.getName().equals(name)) {
                printSingers();
                return;
            }
        }
    }

}
