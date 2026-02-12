package model;

import java.util.ArrayList;

public class Animal {
	// Atributos
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	private int instancia;		
	private String nombre;
	private int edad;
	private String raza;
	private ArrayList<Comida> comidas;
	private ArrayList<String> caracteristicas;
	private ArrayList<String> necesidadesEspeciales;
	private HistorialMedico historialMedico;

	// Constructor 1
	public Animal(String nombre, int edad, ArrayList<Comida> comidas, ArrayList<String> caracteristicas,
			ArrayList<String> necesidadesEspeciales, String raza) {
		instancias++;
		this.instancia = instancias;
		this.nombre = nombre;
		this.edad = edad;
		this.raza = raza;
		this.comidas = comidas;
		this.caracteristicas = caracteristicas;
		this.necesidadesEspeciales = necesidadesEspeciales;
		this.historialMedico = new HistorialMedico(this, "Vacio");
	}

	// Getters & setters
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

	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		Animal a = (Animal) obj;
		
		if(this.instancia == a.getInstancia()) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "ID: " + this.instancia
				+"\nNombre: " + this.nombre
				+"\nEdad: " + this.edad
				+"\nRaza: " + this.raza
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
		return result;
	}
	
}
