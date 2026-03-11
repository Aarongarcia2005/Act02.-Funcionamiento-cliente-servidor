package src;

import java.io.*;
import java.net.*;

public class cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 5000);

            PrintWriter sortida = new PrintWriter(socket.getOutputStream(), true);
            sortida.println("Hola servidor");

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String resposta = entrada.readLine();
            System.out.println("El servidor va respondre: " + resposta);

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
