package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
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
     * @throws IOException 
     * @throws UnknownHostException 
     */
    public static void main(String[] args) throws UnknownHostException, IOException {
        System.out.println("inserisci IP del server!");
        Scanner myObj = new Scanner(System.in);
        String ip = myObj.nextLine();
        System.out.println("inserisci la porta del server");
        int port = myObj.nextInt(); 
        Socket MioSocket= new Socket(ip, port); 
        System.out.println("Connessione stabilita con il server");  
        
        BufferedReader inDalServer = new BufferedReader(new InputStreamReader(MioSocket.getInputStream()));
        PrintWriter outVersoServer = new PrintWriter(MioSocket.getOutputStream(), true);
        System.out.println("inserisci il messaggio da inviare al server");  
        String messaggio = myObj.nextLine();  

        outVersoServer.println(messaggio);
        String risposta = inDalServer.readLine();

        System.out.println("Risposta dal server: " + risposta);
        MioSocket.close();

    }
}
