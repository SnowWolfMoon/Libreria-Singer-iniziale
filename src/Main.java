import java.util.Scanner;

import select_serve.SelectServe;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Music Selection Program!");

        SelectServe.selectSinger(sc);

        System.out.println("Thank you for using the Music Selection Program. Goodbye!");

        sc.close();//È la prima volta che spengo lo scanner, credo.

    }

}
