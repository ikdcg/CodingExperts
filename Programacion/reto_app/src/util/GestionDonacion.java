package util;

import java.util.ArrayList;

import model.Donacion;

public class GestionDonacion {
	// Atributos
	private ArrayList<Donacion> donaciones = new ArrayList<Donacion>();

	// Constructor 1
	public GestionDonacion() {}

	// Getters & setters
	public ArrayList<Donacion> getDonaciones() {
		return donaciones;
	}
	
	public void setDonaciones(ArrayList<Donacion> donaciones) {
		this.donaciones = donaciones;
	}

	// Metodos
	public void addDonacion(Donacion d) {
		donaciones.add(d);
	}

	public void removeDonacion(Donacion d) {
		donaciones.remove(d);
	}
	
}
