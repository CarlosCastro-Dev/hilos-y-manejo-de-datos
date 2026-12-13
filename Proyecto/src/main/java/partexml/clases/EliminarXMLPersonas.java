package partexml.clases;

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

public class EliminarXMLPersonas {
	
	public void Borrar() throws JDOMException, IOException {
		File xmlFile = new File("personas.xml");
		SAXBuilder saxBuilder = new SAXBuilder();
		Document document = saxBuilder.build(xmlFile);
		String id = "22";

		// Obtener el elemento raíz.
		Element raiz = document.getRootElement();

		// Se busca el elemento para eliminarlo de la lista.
		List<Element> personas = raiz.getChildren("persona");
		for (Element p : personas) {
			if (p.getAttributeValue("id").equals(id)) {
				raiz.removeContent(p);
				System.out.println("Se ha eliminado la persona con el id = " + id);
				break;
			}
		}
		
		// Guardar el XML en el archivo personas.xml.
		XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
		xmlOutputter.output(document, new FileWriter("personas.xml"));

		System.out.println("<<< Programa terminado. >>>");
	}
}