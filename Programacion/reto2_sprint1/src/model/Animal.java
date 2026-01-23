package model;

import java.util.ArrayList;

public class Animal {
	// Atributos
	private String name;
	private int age;
	private String breed;
	private String caracteristics;
	private String specialNeeds;
	private ArrayList<Comida> comidasQueCome = new ArrayList<Comida>();
	private HistorialMedico historialMedico;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public Animal(String name, int age, String breed, String caracteristics, String specialNeeds) {
		this.name = name;
		this.age = age;
		this.breed = breed;
		this.caracteristics = caracteristics;
		this.specialNeeds = specialNeeds;
		this.historialMedico = new HistorialMedico("Vacio.");
		instancias++;
		this.instancia = instancias;
	}
	
	// Getters & setters
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCaracteristics() {
		return caracteristics;
	}

	public void setCaracteristics(String caracteristics) {
		this.caracteristics = caracteristics;
	}

	public String getSpecialNeeds() {
		return specialNeeds;
	}

	public void setSpecialNeeds(String specialNeeds) {
		this.specialNeeds = specialNeeds;
	}

	public String getName() {
		return name;
	}

	public String getBreed() {
		return breed;
	}
	
	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	public ArrayList<Comida> getComidasQueCome() {
		return comidasQueCome;
	}

	public void setComidasQueCome(ArrayList<Comida> comidasQueCome) {
		this.comidasQueCome = comidasQueCome;
	}

	public HistorialMedico getHistorialMedico() {
		return historialMedico;
	}

	public void setHistorialMedico(HistorialMedico historialMedico) {
		this.historialMedico = historialMedico;
	}

	// Metodos y funciones
	public void addComida(Comida comida) {
		this.comidasQueCome.add(comida);
	}
	
	public void removeComida(Comida comida) {
		this.comidasQueCome.remove(comida);
	}
	
	@Override
	public String toString() {
		String comidas = null;
		for(int i=0; i<comidasQueCome.size(); i++) {
			comidas = comidas + comidasQueCome.get(i).getNombre() + ", ";
		}
		String result = "Nombre: "+this.name
				+"\nEdad: "+this.age
				+"\nRaza: "+this.breed
				+"\nCaracteristicas: "+this.caracteristics
				+"\nNecesidades especiales: "+this.specialNeeds
				+"\nComidas que come: " + comidas;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		Animal a = (Animal) obj;
		if(this.instancia == a.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}
	
}
