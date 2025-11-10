package sozio.it;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      try {
            System.out.print("Inserisci IP del server: ");
            String ip = scanner.nextLine();


            System.out.print("Inserisci porta: ");
            int port = Integer.parseInt(scanner.nextLine());


            Socket socket = new Socket(ip, port);
            System.out.println(" Connesso al server");


            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            System.out.println(in.readLine());


            boolean esecuzione = true;
            while (esecuzione) {
                System.out.println("Comandi:");
                System.out.println("LOGIN <nome>");
                System.out.println("ADD <testo>");
                System.out.println("LIST");
                System.out.println("DEL <id>");
                System.out.println("QUIT");


                String comando = scanner.nextLine();
                out.println(comando);

                while (true) {
                    String risposta = in.readLine();
                    if (risposta == null) {
                        esecuzione = false;
                        break;
                    }
                    System.out.println(risposta);

                    if (risposta.equals("END") || risposta.equals("BYE") ||
                        risposta.startsWith("OK") || risposta.startsWith("ERR")) {
                        if (risposta.equals("BYE")) esecuzione = false;
                        break;
                    }
                }
            }
            socket.close();
      } catch (IOException e) {
            
        }
    }
    
}