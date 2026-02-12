package util;

import java.util.ArrayList;

import model.SolicitudAdopcion;

public class GestionAdopcion {
	// Atributos
	private ArrayList<SolicitudAdopcion> adopciones = new ArrayList<SolicitudAdopcion>();

	// Constructor 1
	public GestionAdopcion() {}

	// Getters & setters
	public ArrayList<SolicitudAdopcion> getAdopciones() {
		return adopciones;
	}

	public void setAdopciones(ArrayList<SolicitudAdopcion> adopciones) {
		this.adopciones = adopciones;
	}
	
	// Metodos
	public void addAdopcion(SolicitudAdopcion sA) {
		adopciones.add(sA);
	}
	
	public void removeAdopcion(SolicitudAdopcion sA) {
		adopciones.remove(sA);
	}
	
}
