package util;

import java.util.ArrayList;

import model.Gato;
import model.Huron;
import model.Perro;

public class GestionAnimal {
	// Atributos
	ArrayList<Perro> perros = new ArrayList<Perro>();
	ArrayList<Gato> gatos = new ArrayList<Gato>();
	ArrayList<Huron> hurones = new ArrayList<Huron>();
	
	// Constructor 1
	public GestionAnimal() {}

	// Getters & setters
	public ArrayList<Perro> getPerros() {
		return perros;
	}

	public void setPerros(ArrayList<Perro> perros) {
		this.perros = perros;
	}

	public ArrayList<Gato> getGatos() {
		return gatos;
	}

	public void setGatos(ArrayList<Gato> gatos) {
		this.gatos = gatos;
	}

	public ArrayList<Huron> getHurones() {
		return hurones;
	}

	public void setHurones(ArrayList<Huron> hurones) {
		this.hurones = hurones;
	}

	// Metodos
	public void addPerro(Perro perro) {
		perros.add(perro);
	}
	
	public void removePerro(Perro perro) {
		perros.remove(perro);
	}
	
	public void addGato(Gato gato) {
		gatos.add(gato);
	}
	
	public void removeGato(Gato gato) {
		gatos.remove(gato);
	}
	
	public void addHuron(Huron huron) {
		hurones.add(huron);
	}
	
	public void removeHuron(Huron huron) {
		hurones.remove(huron);
	}

	@Override
	public String toString() {
		String result = "[PERROS]\n";
		for(int i=0; i<perros.size(); i++) {
			result = result + " - " + perros.get(i).getNombre() + "\n";
		}
		result = result + "[GATOS]\n";
		for(int i=0; i<gatos.size(); i++) {
			result = result + " - " + gatos.get(i).getNombre() + "\n";
		}
		result = result + "[HURÓNES]\n";
		for(int i=0; i<hurones.size(); i++) {
			result = result + " - " + hurones.get(i).getNombre() + "\n";
		}
		return result;
	}
	
}
