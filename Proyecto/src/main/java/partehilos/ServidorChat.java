package partehilos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ServidorChat {
	static CopyOnWriteArrayList<PrintWriter> listaClientes = new CopyOnWriteArrayList<>();
	static ConcurrentHashMap<String, PrintWriter> registro = new ConcurrentHashMap<>();

	public static void main(String[] args) throws IOException {
		Scanner sn = new Scanner(System.in);
		System.out.println("Servidor escuhando por el puerto 8000 a la espera de usuarios");

		try (ServerSocket ser = new ServerSocket(8000)) {
			while (true) {
				Socket cliente = ser.accept();
				Thread hilo = new Thread(() -> {

					try {
						BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
						PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
						boolean registrado = false;
						String mensaje;
						String nombre = null;// Lo pongo en null para distinguir de cuando he recibido o no algo
						try {
							nombre = entrada.readLine();// Lee el primer dato que es el nombre
							if (nombre != null) {
								listaClientes.add(salida);
								registro.put(nombre, salida);
								registrado = true;
								mensaje = " *" + nombre + " entra en la sala";
								difundir(mensaje);
							}

							while ((mensaje = entrada.readLine()) != null) {
								int aux=0;
								if(mensaje.equals("/quien")) {
									salida.println("en la sala:");
									for (Map.Entry<String, PrintWriter> user : registro.entrySet()) {
										String key = user.getKey();
										PrintWriter val = user.getValue();
										
										salida.println(key);
									}
								} else {
									mensaje = nombre + ": " + mensaje;
									difundir(mensaje);
								}
							}
						} catch (IOException e) {
							System.out.println("Un cliente ha salido inesperadamente");
							
						} finally {
							mensaje = " *" + nombre + " sale de la sala";
							try {
								if (registrado) {
									listaClientes.remove(salida);
									difundir(mensaje);
								}

								entrada.close();
								cliente.close();
								salida.close();
								sn.close();
							} catch (IOException e) {
								System.err.println("Error en la salida");
							}

						}
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} 

				});
				hilo.start();
			}
		}

	}

	public static void difundir(String mensaje) {
		System.out.println(mensaje);
		for (PrintWriter cliente : listaClientes) {//Itera la lista de clientes y luego difunde los mensajes de estos
			cliente.println(mensaje);
		}
	}

}
