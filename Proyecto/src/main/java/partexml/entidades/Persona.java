package partexml.entidades;

import java.io.Serializable;
import lombok.Data;

@Data
public class Persona implements Serializable {

	private int id;
	private String nombre;
	private int edad;
	private boolean esHombre;

	public Persona(int id, String nombre, int edad, boolean esHombre) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
		this.esHombre = esHombre;
	}

	public Persona() {
		super();
		this.id = 0;
		this.nombre = "";
		this.edad = 0;
		this.esHombre = false;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public boolean isEsHombre() {
		return esHombre;
	}

	public void setEsHombre(boolean esHombre) {
		this.esHombre = esHombre;
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", esHombre=" + esHombre + "]";
	}

	

}
