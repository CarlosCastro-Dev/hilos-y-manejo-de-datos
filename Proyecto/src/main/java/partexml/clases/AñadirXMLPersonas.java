package partexml.clases;

import java.io.File;
import java.io.FileWriter;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

public class AñadirXMLPersonas {

	public void Añadir()throws Exception {
		File xmlFile = new File ("personas.xml");
		SAXBuilder saxBuilder = new SAXBuilder();
		Document document = saxBuilder.build(xmlFile);
		
		// Obtener el elemento raíz.
		Element raiz = document.getRootElement();
		
		// Añadir un nuevo nodo.
		Element p1 = new Element("persona");
		p1.setAttribute("id", "2");
		p1.addContent(new Element("nombre").setText("Eugenia de Montijo"));
		p1.addContent(new Element("edad").setText("101"));
		raiz.addContent(p1);

		// Guardar el XML en el archivo personas.xml.
		XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
		xmlOutputter.output(document, new FileWriter("personas.xml"));
		
		System.out.println ("<<< Programa terminado. >>>");
	}

}
