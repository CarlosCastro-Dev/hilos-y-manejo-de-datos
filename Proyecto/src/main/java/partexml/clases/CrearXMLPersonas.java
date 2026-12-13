package partexml.clases;

import java.io.FileWriter;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

public class CrearXMLPersonas {

	public void Crear() throws Exception {
		// Crear el elemento raíz.
		Element raiz = new Element("personas");

		// Añadir elementos hijos.
		Element p1 = new Element("persona");
		p1.setAttribute("id", "1");
		p1.addContent(new Element("nombre").setText("Juan"));
		p1.addContent(new Element("edad").setText("30"));
		raiz.addContent(p1);

		Element p2 = new Element("persona");
		p2.setAttribute("id", "2");
		p2.addContent(new Element("nombre").setText("Ana"));
		p2.addContent(new Element("edad").setText("25"));
		raiz.addContent(p2);

		// Crear un documento.
		Document document = new Document(raiz);

		// Guardar el XML en el archivo personas.xml.
		XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
		xmlOutputter.output(document, new FileWriter("personas.xml"));

		// Imprimir por consola.
		String salida = xmlOutputter.outputString(document);
		System.out.println(salida);

		System.out.println("<<< Programa terminado. >>>");
	}
}