package partexml.entidades;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

public class PersonaXML {
	public void Añadir(Persona p, String namefile) throws Exception {
		File xmlFile = new File(namefile);
		SAXBuilder saxBuilder = new SAXBuilder();//Lee el documento XML y lo interpreta a un objeto
		Document document = saxBuilder.build(xmlFile);

		// Obtener el elemento raíz.
		Element raiz = document.getRootElement();

		// Añadir un nuevo nodo.
		Element p1 = new Element("persona");
		p1.setAttribute("id", String.valueOf(p.getId()));
		p1.addContent(new Element("nombre").setText(p.getNombre()));
		p1.addContent(new Element("edad").setText(String.valueOf(p.getEdad())));
		raiz.addContent(p1);

		// Guardar el XML en el archivo personas.xml.
		XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
		xmlOutputter.output(document, new FileWriter(namefile));

		System.out.println("<<< Programa terminado. >>>");
	}

	public void Crear(String namefile) throws Exception {
		// Crear el elemento raíz.
		Element raiz = new Element("personas");

		
		// Crear un documento.
		Document document = new Document(raiz);

		// Guardar el XML en el archivo personas.xml.
		XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
		xmlOutputter.output(document, new FileWriter(namefile));

		// Imprimir por consola.
		String salida = xmlOutputter.outputString(document);
		System.out.println(salida);

	}

	public void Editar(Persona p, String namefile) {
		try {
			File file = new File(namefile);
			SAXBuilder saxBuilder = new SAXBuilder();
			Document document = saxBuilder.build(file);

			// 1. Obtener el elemento raíz (ej: <personas>)
			Element raiz = document.getRootElement();

			// 2. Obtener la lista de hijos (ej: todas las <persona>)
			List<Element> listaPersonas = raiz.getChildren(p.toString());

			if (!listaPersonas.isEmpty()) {
				// Tomamos la primera persona como ejemplo
				Element primeraPersona = listaPersonas.get(0);

				// Opción A: Modificar el TEXTO de un subelemento (ej: <nombre>)
				Element nombre = primeraPersona.getChild("nombre");
				if (nombre != null) {
					nombre.setText("Nuevo Nombre Modificado");
				}

				// Opción B: Modificar o añadir un ATRIBUTO (ej: id="1")
				primeraPersona.setAttribute("id", "99");
			}

			// 3. GUARDAR los cambios de vuelta al archivo físico
			XMLOutputter xmlOutput = new XMLOutputter();
			// Format.getPrettyFormat() hace que el XML quede bien tabulado
			xmlOutput.setFormat(Format.getPrettyFormat());

			try (FileWriter writer = new FileWriter(file)) {
				xmlOutput.output(document, writer);
			}

			System.out.println("¡XML modificado y guardado correctamente!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void Borrar(Persona p, String namefile) throws JDOMException, IOException {
		File xmlFile = new File(namefile);
		SAXBuilder saxBuilder = new SAXBuilder();
		Document document = saxBuilder.build(xmlFile);
		String id = String.valueOf(p.getId());

		// Obtener el elemento raíz.
		Element raiz = document.getRootElement();

		// Se busca el elemento para eliminarlo de la lista.
		List<Element> personas = raiz.getChildren("persona");
		for (Element per : personas) {
			if (per.getAttributeValue("id").equals(id)) {
				raiz.removeContent(per);
				System.out.println("Se ha eliminado la persona con el id = " + id);
				break;
			}
		}

		// Guardar el XML en el archivo personas.xml.
		XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
		xmlOutputter.output(document, new FileWriter(namefile));

	}

	public void Leer(String namefile) throws Exception {
		File file = new File("personas.xml");
		SAXBuilder saxBuilder = new SAXBuilder();

		// Lee el fichero XML y crea el objeto Document.
		Document document = saxBuilder.build(file);

		// Obtener el elemento raíz.
		Element raiz = document.getRootElement();

		if (raiz.getChildren().size() > 0) {
			// Recorrer los elementos hijos.
			for (Element persona : raiz.getChildren("persona")) {
				String id = persona.getAttributeValue("id");
				String nombre = persona.getChildText("nombre");
				String edad = persona.getChildText("edad");
				System.out.printf("ID: %s, Nombre: %s, Edad: %s.\n", id, nombre, edad);
			}
		} else {
			System.out.println("Documento XML vacio.");
		}

	}

	public void Modificar(Persona p,String namefile) {
		try {
			String idOld = String.valueOf(p.getId());
			String idNew = String.valueOf(idOld+"1");
			String nombreNew = p.getNombre();
			String edadNew = String.valueOf(p.getEdad());

			File file = new File("personas.xml");
			SAXBuilder saxBuilder = new SAXBuilder();
			Document document = saxBuilder.build(file);

			// 1. Obtener el nodo raíz <personas>
			Element raiz = document.getRootElement();

			// 2. Obtener la lista de etiquetas <persona>
			List<Element> listaPersonas = raiz.getChildren("persona");

			// 3. Recorrer las personas para buscar el ID que queremos modificar
			for (Element persona : listaPersonas) {
				String id = persona.getAttributeValue("id");

				if (idOld==id) {
					// Modificar con los valores nuevos.

					Element idHijo = persona.getChild("id");
					if (idHijo != null) {
						idHijo.setText(idNew);
					}

					Element nombreHijo = persona.getChild("nombre");
					if (nombreHijo != null) {
						nombreHijo.setText(nombreNew);
					}

					// Cambiamos <edad>25</edad> por <edad>45</edad>
					Element edadHijo = persona.getChild("edad");
					if (edadHijo != null) {
						edadHijo.setText(edadNew);
					}

					// --- MODIFICAR ATRIBUTOS (Opcional, por si quieres corregir los de la línea
					// 22) ---
					// Modifica el atributo nombre="..." y edad="..."
					// persona.setAttribute("nombre", "María José");
					// persona.setAttribute("edad", "45");

					break; // Ya encontramos el nodo, salimos del bucle
				}
			}

			// 4. Guardar los cambios en el archivo físico
			XMLOutputter xmlOutput = new XMLOutputter();
			xmlOutput.setFormat(Format.getPrettyFormat()); // Mantiene el XML ordenado

			try (FileWriter writer = new FileWriter(file)) {
				xmlOutput.output(document, writer);
			}

			System.out.println("¡Persona con ID " + idOld + " modificada con éxito!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
