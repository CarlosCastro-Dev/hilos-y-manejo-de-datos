package partejson.clases;

import partejson.entidades.Empleado;

public class ArchivosJSONMain {

	public static void main(String[] args) {
		String nameFile="empleados.json";
		Empleado em = new Empleado(0,"Badajoz",101,45550.00);
		EmpleadoJSON eJSON = new EmpleadoJSON();
		
		try {
			eJSON.InsertarJsonEmpleado(em, nameFile);
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
		
		Empleado em1 = new Empleado(1,"Garcia",10,1500);
		Empleado em2= new Empleado(2,"Pérez",20,1850.50);
		Empleado em3 = new Empleado(3,"Lopez",30,1600);
		try {
			eJSON.AñadirJsonEmpleado(em1, nameFile);;
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
		
		try {
			eJSON.EditarJsonEmpleado(em3, nameFile);;
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
		
		try {
			for (int i = 1; i <=20; i++) {
				em.setId(i);
				eJSON.BorrarJsonEmpleado(em.getId(), nameFile);
			}
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
	}

}
