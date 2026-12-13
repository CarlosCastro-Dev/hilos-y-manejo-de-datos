package partexml.clases;

import java.util.Scanner;

import partexml.entidades.Persona;
import partexml.entidades.PersonaXML;

public class XMLPersona {

	public static void main(String[] args) throws Exception {
		PersonaXML fichero = new PersonaXML();
		
		Persona p1 = new Persona(1,"Manuel",40,true);
		Persona p2 = new Persona(2,"Carlos",20,true);
		Persona p3 = new Persona(3,"Angelines",67,false);
		Persona p4 = new Persona(4,"Paco",55,true);

		boolean stop = false;
		Scanner sn = new Scanner(System.in);

		do {
			System.out.println("Introduce '1' para crear el XML");
			System.out.println("'2' para añadir un elemento al XML");
			System.out.println("'3' para editar el XML");
			System.out.println("'4' para modificar un elemento del XML");
			System.out.println("'5' para leer el XML");
			System.out.println("'6' para eliminar un elemento con un ID concreto del XML");
			int opcion = sn.nextInt();
			switch (opcion) {
			case 1:
				fichero.Crear("personas.xml");
				break;
			case 2:
				fichero.Añadir(p1,"personas.xml");
				break;
			case 3:
				fichero.Editar(p2,"personas.xml");
				break;
			case 4:
				fichero.Modificar(p4, "personas.xml");
				break;
			case 5:
				fichero.Leer("personas.xml");
				break;
			case 6:
				fichero.Borrar(p3, "personas.xml");
				break;
			default:
				System.out.println("Saliendo del programa...");
				stop = true;
			}
		} while (!stop);
		sn.close();
	}

}
