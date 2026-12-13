package partexml.clases;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class ModificarXMLPersonas {
    public void Modificar() {
        try {
    		String idOld = "5";
    		String idNew = "5";
    		String nombreNew = "Paz Vega";
    		String edadNew = "18";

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
                
                if (idOld.equals(id)) {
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
                    
                    // --- MODIFICAR ATRIBUTOS (Opcional, por si quieres corregir los de la línea 22) ---
                    // Modifica el atributo nombre="..." y edad="..."
                    //persona.setAttribute("nombre", "María José");
                    //persona.setAttribute("edad", "45");
                    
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
