package partecsv;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

public class DeserializarCSV {

	public static void main(String[] args) throws FileNotFoundException {
		BufferedReader br = new BufferedReader (new FileReader("persona.csv"));
		
		CsvToBean<Persona> csvToBean = new CsvToBeanBuilder<Persona>(br)//Convertira el CSV a objetos 
				.withType(Persona.class)//Aqui digo de que clase seran los objetos
				.withIgnoreLeadingWhiteSpace(true).build();
		List<Persona> personas = csvToBean.parse();
		for (Persona p : csvToBean) {
			System.out.println(p);
		}

	}

}
