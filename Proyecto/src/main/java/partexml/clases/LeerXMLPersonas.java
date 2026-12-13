package partexml.clases;

import java.io.File;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.input.SAXBuilder;

public class LeerXMLPersonas {

	public void Leer() throws Exception {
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
		}
		else {
			System.out.println ("Documento XML vacio.");
		}
		
		
		System.out.println ("<<< Programa terminado. >>>");
	}

}
