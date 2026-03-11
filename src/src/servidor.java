package src;

import java.io.*;
import java.net.*;

public class servidor {
    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(5000);
            System.out.println("Servidor esperant connexió...");

            while (true) {
                Socket socket = servidor.accept();
                System.out.println("Client connectat: " + socket.getInetAddress());

                new Thread(() -> {
                    try {
                        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                        String missatge = entrada.readLine();
                        System.out.println("Client diu: " + missatge);

                        PrintWriter sortida = new PrintWriter(socket.getOutputStream(), true);
                        sortida.println("Hola des del servidor");

                        socket.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
