package util;

import java.util.ArrayList;

import model.SolicitudVoluntario;

public class GestionVoluntario {
	// Atributos
	private ArrayList<SolicitudVoluntario> solicitudes = new ArrayList<SolicitudVoluntario>();

	// Constructor 1
	public GestionVoluntario() {}

	// Getters & setters
	public ArrayList<SolicitudVoluntario> getVoluntaryForms() {
		return solicitudes;
	}

	public void setVoluntaryForms(ArrayList<SolicitudVoluntario> voluntaryForms) {
		this.solicitudes = voluntaryForms;
	}
	
	// Metodos
	public void addSolicitudVoluntario(SolicitudVoluntario sV) {
		solicitudes.add(sV);
	}
	
	public void removeSolicitudVoluntario(SolicitudVoluntario sV) {
		solicitudes.remove(sV);
	}
}
