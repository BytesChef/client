package com.example;

import java.util.Scanner;

/**
 * Hello world!
 */
public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * @param args The arguments of the program.
     */
    public static void main(String[] args) {
        System.out.println("inserisci IP del server!");
        Scanner myObj = new Scanner(System.in);
        String ip = myObj.nextLine();
        System.out.println("inserisci la porta del server");
        int port = myObj.nextInt();
    }
}
