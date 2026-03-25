package model;

public class Actividad {
	// Atributos
	private int id;
	private String nombre;
	private boolean disp;	// Disponibilidad
	
	// Constructor
	public Actividad(int id, String nombre, boolean disp) {
		this.id = id;
		this.nombre = nombre;
		this.disp = disp;
	}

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

	public boolean isDisp() {
		return disp;
	}

	public void setDisp(boolean disp) {
		this.disp = disp;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		Actividad a = (Actividad) obj;
		if(this.id == a.getId()) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "ID: " + this.id
				+ "\nNombre: " + this.nombre
				+ "\nDisponibilidad: ";
		if(disp == true) {
			result = result + "Disponible";
		} else {
			result = result + "No disponible";
		}
		return result;
	}
		
}
