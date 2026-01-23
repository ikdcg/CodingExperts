package util;

import java.util.ArrayList;

import model.RecursoEducativo;

public class GestionRecursosEducativos {
	// Atributos
	private ArrayList<RecursoEducativo> recursosEducativos = new ArrayList<RecursoEducativo>();

	// Constructor 1
	public GestionRecursosEducativos() {}

	// Getters & setters
	public ArrayList<RecursoEducativo> getRecursosEducativos() {
		return recursosEducativos;
	}

	public void setAdopciones(ArrayList<RecursoEducativo> recursosEducativos) {
		this.recursosEducativos = recursosEducativos;
	}
	
	// Metodos
	public void addRecursoEducativo(RecursoEducativo rE) {
		recursosEducativos.add(rE);
	}
	
	public void removeRecursoEducativo(RecursoEducativo rE) {
		recursosEducativos.remove(rE);
	}
}
