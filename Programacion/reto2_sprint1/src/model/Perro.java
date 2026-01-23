package model;

public class Perro extends Animal {
	// Atributos
	private HistorialMedico historialMed;
	
	// Constructor 1
	public Perro(String name, int age, String breed, String caracteristics, String specialNeeds) {
		super(name, age, breed, caracteristics, specialNeeds);
		this.historialMed = new HistorialMedico("Vacio.");
	}

	// Getters & setters
	public HistorialMedico getHistorialMed() {
		return historialMed;
	}

	public void setHistorialMed(HistorialMedico historialMed) {
		this.historialMed = historialMed;
	}
	
	// Esta clase hereda los metodos de Animal
	
}
