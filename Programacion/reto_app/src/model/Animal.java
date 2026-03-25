package model;

import java.util.ArrayList;

public class Animal {
	// Atributos
	private int id;
	private String nombre;
	private int edad;
	private String raza;
	private double peso;
	private boolean disp;
	private ArrayList<Comida> comidas;
	private ArrayList<String> caracteristicas;
	private ArrayList<String> necesidadesEspeciales;
	private HistorialMedico historialMedico;
	
	// Constructor 1
	public Animal(int id, String nombre, int edad, String raza, double peso, boolean disp) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
		this.raza = raza;
		this.peso = peso;	// kilos (K)
		this.disp = disp;
		this.comidas = new ArrayList<Comida>();
		this.caracteristicas = new ArrayList<String>();
		this.necesidadesEspeciales = new ArrayList<String>();
		this.historialMedico = null;
	}
	
	// Constructor 2
	public Animal() {}

	// Getters & setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public boolean isDisp() {
		return disp;
	}

	public void setDisp(boolean disp) {
		this.disp = disp;
	}

	public ArrayList<Comida> getComidas() {
		return comidas;
	}

	public void setComidas(ArrayList<Comida> comidas) {
		this.comidas = comidas;
	}

	public ArrayList<String> getCaracteristicas() {
		return caracteristicas;
	}

	public void setCaracteristicas(ArrayList<String> caracteristicas) {
		this.caracteristicas = caracteristicas;
	}

	public ArrayList<String> getNecesidadesEspeciales() {
		return necesidadesEspeciales;
	}

	public void setNecesidadesEspeciales(ArrayList<String> necesidadesEspeciales) {
		this.necesidadesEspeciales = necesidadesEspeciales;
	}

	public HistorialMedico getHistorialMedico() {
		return historialMedico;
	}

	public void setHistorialMedico(HistorialMedico historialMedico) {
		this.historialMedico = historialMedico;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		Animal a = (Animal) obj;
		
		if(this.id == a.getId()) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "ID: " + this.id
				+"\nNombre: " + this.nombre
				+"\nEdad: " + this.edad
				+"\nRaza: " + this.raza
				+"\nPeso: " + this.peso + " K"
				+"\nComidas:\n";
		for (int i=0; i<this.comidas.size(); i++) {
			result = result + " - " + this.comidas.get(i).getNombre() + "\n";
		}
		result = result + "Caracterisricas:\n";
		for (int i=0; i<this.caracteristicas.size(); i++) {
			result = result + " - " + this.caracteristicas.get(i) + "\n";
		}
		result = result + "Necesidades especiales:\n";
		for (int i=0; i<this.necesidadesEspeciales.size(); i++) {
			result = result + " - " + this.necesidadesEspeciales.get(i) + "\n";
		}
		result = result + "Disponibilidad: ";
		if(this.isDisp()) {
			result = result + "Disponible \n";
		} else {
			result = result + "No disponible \n";
		}
		return result;
	}
	
}
