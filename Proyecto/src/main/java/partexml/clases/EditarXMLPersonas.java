package partexml.clases;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class EditarXMLPersonas {
    public void Editar() {
        try {
            File file = new File("personas.xml");
            SAXBuilder saxBuilder = new SAXBuilder();
            Document document = saxBuilder.build(file);
            
            // 1. Obtener el elemento raíz (ej: <personas>)
            Element raiz = document.getRootElement();
            
            // 2. Obtener la lista de hijos (ej: todas las <persona>)
            List<Element> listaPersonas = raiz.getChildren("persona");
            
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
}
