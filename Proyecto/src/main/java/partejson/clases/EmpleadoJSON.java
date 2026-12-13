package partejson.clases;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import partejson.entidades.Empleado;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class EmpleadoJSON {
	
	public void InsertarJsonEmpleado(Empleado empleado, String nameFile) {
		ObjectMapper objectMapper = new ObjectMapper();
		
		Map<String, Object> mapEmpleado = new HashMap<>();
		mapEmpleado.put("id",empleado.getId());
		mapEmpleado.put("apellido",empleado.getApellido());
		mapEmpleado.put("dep",empleado.getDep());
		mapEmpleado.put("salario",empleado.getSalario());
		
		try {
			File file = new File(nameFile);
			List<Map<String, Object>> listaEmpleados = new ArrayList<>();
			
			if(file.exists() && file.length() >0) {
				listaEmpleados = objectMapper.readValue(file, new TypeReference<List<Map<String, Object>>>() {});
			}
			listaEmpleados.add(mapEmpleado);
			
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, listaEmpleados);
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
	}
	
	public void AñadirJsonEmpleado(Empleado empleado, String nameFile) {
		ObjectMapper objectMapper = new ObjectMapper();

		try {
			File file = new File(nameFile);
			List<Empleado> listaEmpleados = new ArrayList<>();
			
			if(file.exists() && file.length() >0) {
				listaEmpleados = objectMapper.readValue(file, new TypeReference<List<Empleado>>() {});
			}
			listaEmpleados.add(empleado);

		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
	}
	
	public void EditarJsonEmpleado(Empleado empleado, String nameFile) {
		ObjectMapper objectMapper = new ObjectMapper();

		try {
			File file = new File(nameFile);
			List<Empleado> listaEmpleados = new ArrayList<>();
			
			if(file.exists() && file.length() >0) {
				listaEmpleados = objectMapper.readValue(file, new TypeReference<List<Empleado>>() {});
			}
			Iterator<Empleado> iterator = listaEmpleados.iterator();
			while(iterator.hasNext()) {
				Empleado empleadoOld = iterator.next();
				if(empleadoOld.getId() == empleado.getId()) {
					empleadoOld.setApellido(empleado.getApellido());
					empleadoOld.setDep(empleado.getDep());
					empleadoOld.setSalario(empleado.getSalario());
				}
			}
			
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, listaEmpleados);
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
	}
	
	public void BorrarJsonEmpleado(int id, String nameFile) {
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			File file = new File(nameFile);
			List<Empleado> listaEmpleados = new ArrayList<>();
			
			if(file.exists() && file.length() >0) {
				listaEmpleados = objectMapper.readValue(file, new TypeReference<List<Empleado>>() {});
			}
			Iterator<Empleado> iterator = listaEmpleados.iterator();
			while(iterator.hasNext()) {
				Empleado empleado = iterator.next();
				if(empleado.getId() == id) {
					iterator.remove();
				}
			}
			
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, listaEmpleados);
		}catch(Exception e) {
			System.out.println("Error al escribir el archivo JSON: "+nameFile+":"+e.getMessage());
		}
	}
}
