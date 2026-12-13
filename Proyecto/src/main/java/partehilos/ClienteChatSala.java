package partehilos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

// Cliente de la sala de chat. Uso: java ClienteChatSala.java
public class ClienteChatSala {
  public static void main(String[] args) throws IOException {
    Scanner teclado = new Scanner(System.in);
    try (Socket socket = new Socket("localhost", 8000)) {
      BufferedReader entrada =
          new BufferedReader(new InputStreamReader(socket.getInputStream()));
      PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

      // Un hilo escucha al servidor y escribe todo lo que llega
      Thread oyente = new Thread(() -> {
        try {
          String linea;
          while ((linea = entrada.readLine()) != null) {
            System.out.println(linea);
          }
        } catch (IOException e) {
          // el socket se ha cerrado: no hay nada más que escuchar
        }
      });
      oyente.setDaemon(true);
      oyente.start();

      // main lee el teclado y envía cada línea
      System.out.print("tu apodo: ");
      salida.println(teclado.nextLine());
      while (teclado.hasNextLine()) {
        String linea = teclado.nextLine();
        if (linea.equals("/salir")) {
          break;
        }
        salida.println(linea);
      }
    }
  }
}
