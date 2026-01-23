package util;

import java.util.ArrayList;

import model.AdoptionForm;

public class GestionAdopciones {
	// Atributos
	private ArrayList<AdoptionForm> adopciones = new ArrayList<AdoptionForm>();

	// Constructor 1
	public GestionAdopciones() {}

	// Getters & setters
	public ArrayList<AdoptionForm> getAdopciones() {
		return adopciones;
	}

	public void setAdopciones(ArrayList<AdoptionForm> adopciones) {
		this.adopciones = adopciones;
	}
	
	// Metodos
	public void addAdopcion(AdoptionForm aF) {
		adopciones.add(aF);
	}
	
	public void removeAdopcion(AdoptionForm aF) {
		adopciones.remove(aF);
	}
	
}
