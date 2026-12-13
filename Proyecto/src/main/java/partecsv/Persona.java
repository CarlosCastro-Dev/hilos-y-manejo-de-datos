package partecsv;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvBindByPosition;

@JsonPropertyOrder({"edd","nombre"})
public class Persona {
	@JsonProperty("nombre")
	@JacksonXmlProperty(localName="nombre")
	@CsvBindByPosition(position =0)
	@CsvBindByName(column= "nombre")
	private String nombre;
	
	@JsonProperty("edad")
	@JacksonXmlProperty(localName="edad")
	@CsvBindByPosition(position =1)
	@CsvBindByName(column= "edad")
	private int edad;

	public Persona(String nombre, int edad) {
		super();
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public Persona() {
		super();
		this.nombre = "";
		this.edad = 0;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
	}
	
	
}
