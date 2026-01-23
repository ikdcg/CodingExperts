package util;

import java.util.ArrayList;

import model.Actividad;

public class GestionActividades {
	// Atributos
	private ArrayList<Actividad> actividades = new ArrayList<Actividad>();
	
	// Constructor 1
	public GestionActividades() {}

	// Getters & setters
	public ArrayList<Actividad> getActividades() {
		return actividades;
	}

	public void setActividades(ArrayList<Actividad> actividades) {
		this.actividades = actividades;
	}

	// Metodos
	public void addActividad(Actividad actividad) {
		actividades.add(actividad);
	}
	
	public void removeActividad(Actividad actividad) {
		actividades.remove(actividad);
	}
	
	public Actividad getActividad(String nombreActividad) {
		for(int i=0; i<actividades.size(); i++) {
			if(actividades.get(i).getNombre().equals(nombreActividad)) {
				return actividades.get(i);
			}
		}
		return null;
	}
	
}
