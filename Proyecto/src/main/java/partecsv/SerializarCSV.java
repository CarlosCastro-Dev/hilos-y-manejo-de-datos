package partecsv;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;

public class SerializarCSV {

	public static void main(String[] args) throws IOException, CsvDataTypeMismatchException, CsvRequiredFieldEmptyException {
		Persona persona = new Persona("Ana", 25);

		FileWriter fw = new FileWriter("persona.csv");
		//Creo un objeto capaz de convertir un objeto en CSV para poner en un archivo
		StatefulBeanToCsv<Persona> beanToCsv = new StatefulBeanToCsvBuilder<Persona>(fw).build();
		beanToCsv.write(persona);//Escribo el objeto llamado persona al archivo ya creado

		fw.close();

		
		List<Persona> personas = Arrays.asList( 
				 new Persona("Ana",90), 
				 new Persona("Joaquín",92), 
				 new Persona("María",45), 
				 new Persona("Jesus",33) 
		);
		FileWriter fw2 = new FileWriter("persona.csv"); 
		StatefulBeanToCsv<Persona> personasBeanToCsv= new StatefulBeanToCsvBuilder<Persona>(fw2).build();
		personasBeanToCsv.write(personas);//Escribo en el archivo ya creado la lista personas
		fw2.close();
		 

	}

}
