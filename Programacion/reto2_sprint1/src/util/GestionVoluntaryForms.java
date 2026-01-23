package util;

import java.util.ArrayList;

import model.VoluntaryForm;

public class GestionVoluntaryForms {
	// Atributos
	private ArrayList<VoluntaryForm> voluntaryForms = new ArrayList<VoluntaryForm>();

	// Constructor 1
	public GestionVoluntaryForms() {}

	// Getters & setters
	public ArrayList<VoluntaryForm> getVoluntaryForms() {
		return voluntaryForms;
	}

	public void setVoluntaryForms(ArrayList<VoluntaryForm> voluntaryForms) {
		this.voluntaryForms= voluntaryForms;
	}
	
	// Metodos
	public void addVoluntaryForm(VoluntaryForm vF) {
		voluntaryForms.add(vF);
	}
	
	public void removeVoluntaryForm(VoluntaryForm vF) {
		voluntaryForms.remove(vF);
	}
}
