package util;

import java.util.ArrayList;

import model.Comida;

public class GestionComidas {
	// Atributos
	private ArrayList<Comida> comidas = new ArrayList<Comida>();
	
	// Constructor 1
	public GestionComidas() {}

	// Getters & setters
	public ArrayList<Comida> getComidas() {
		return comidas;
	}

	public void setComidas(ArrayList<Comida> comidas) {
		this.comidas = comidas;
	}

	// Metodos
	public void addComida(Comida comida) {
		comidas.add(comida);
	}
	
	public void removeComida(Comida comida) {
		comidas.remove(comida);
	}
	
}
