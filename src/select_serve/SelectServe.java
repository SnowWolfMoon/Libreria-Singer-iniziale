package select_serve;

import java.util.Scanner;

import singer_card.SingerServe;
import user_music_library.utenti;

public class SelectServe {
    public static void selectSinger(Scanner sc){

        utenti user = new utenti();
        // Aggiungi utenti di esempio
        user.addUser("sandro");
        user.addUser("noah");
        user.addUser("zion");
        user.addUser("alberto");

        while (true) {

            System.out.println("-------------------");

            System.out.println("1. Aggiungi un utente");
            System.out.println("2. Stampa tutti i utenti");
            System.out.println("3. Esci");
            System.out.println("4. Seleziona un utente: ");
            System.out.print("Scegli un'opzione: ");
            int scelta = sc.nextInt();
            sc.nextLine(); // Consuma il carattere di nuova riga rimasto nel buffer

            while (true) {

                if (scelta >= 1 && scelta <= 4) {
                    break;
                } else {
                    System.out.printf("Opzione selezionata: %d non è un numero valido%n", scelta);
                    System.out.println("Scegli un'opzione: ");
                    scelta = sc.nextInt();
                    sc.nextLine();
                }

            }

            System.out.println();

            switch (scelta) {
                case 1->user.addUser(sc);
                case 2->user.printUsers();
                case 3->System.out.println("Uscita dal programma.");
                //default->System.out.println("Opzione non valida. Riprova.");
                default->System.out.println("Opzione non valida. Riprova.");
            }

            if (scelta==3){
                break;

            }else if (scelta==4){
                SingerServe serve1 = user.selectUser(sc);

                if (serve1==null){
                    System.out.println("Utente non trovato");
                    continue;
                }



                while (true) {
                System.out.println("1. Aggiungi un cantante");
                System.out.println("2. Stampa tutti i cantanti");
                System.out.println("3. Esci");
                System.out.println("4. Scegli un cantante: ");
                System.out.print("Scegli un'opzione: ");
                int scelta2 = sc.nextInt();
                sc.nextLine(); // Consuma il carattere di nuova riga rimasto nel buffer

                System.out.println();

                switch (scelta2) {
                    case 1->serve1.addSinger(sc);
                    case 2->serve1.printSingers();
                    case 3 -> System.out.println("Ritorno al menu principale.");
                    case 4->serve1.printSingers(sc);
                    //default->System.out.println("Opzione non valida. Riprova.");
                    default->System.out.println("Opzione non valida. Riprova.");
                }

                if (scelta2==3){
                    break;
                }

                }
        }




        }

    }


}
