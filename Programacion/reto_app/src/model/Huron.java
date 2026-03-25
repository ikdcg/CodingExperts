package model;

public class Huron extends Animal {
	
	// Constructor 1
	public Huron() {}

	// Metodos
	@Override
	public String toString() {
		String result = "ID: " + this.getId()
				+"\nNombre: " + this.getNombre()
				+"\nEdad: " + this.getEdad()
				+"\nPeso: " + this.getPeso() + " K"
				+"\nComidas:\n";
		for (int i=0; i<this.getComidas().size(); i++) {
			result = result + " - " + this.getComidas().get(i).getNombre() + "\n";
		}
		result = result + "Caracterisricas:\n";
		for (int i=0; i<this.getCaracteristicas().size(); i++) {
			result = result + " - " + this.getCaracteristicas().get(i) + "\n";
		}
		result = result + "Necesidades especiales:\n";
		for (int i=0; i<this.getNecesidadesEspeciales().size(); i++) {
			result = result + " - " + this.getNecesidadesEspeciales().get(i) + "\n";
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
