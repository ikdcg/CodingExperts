package model;

public class Actividad {
	// Atributos
	private String nombre;
	private boolean disponibilidad;
	private String requisitos;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public Actividad(String nombre, boolean disponibilidad, String requisitos) {
		this.nombre = nombre;
		this.disponibilidad = disponibilidad;
		this.requisitos = requisitos;
		instancias++;
		this.instancia = instancias;
	}
	
	// Getters & setters
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public boolean isDisponibilidad() {
		return disponibilidad;
	}
	public void setDisponibilidad(boolean disponibilidad) {
		this.disponibilidad = disponibilidad;
	}
	public String getRequisitos() {
		return requisitos;
	}
	public void setRequisitos(String requisitos) {
		this.requisitos = requisitos;
	}
	
	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	// Metodos y funciones
	@Override
	public String toString() {
		String result = "Nombre: "+this.nombre
				+"\nDisponible: "+this.disponibilidad
				+"\nRequisitos: "+this.requisitos;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		Actividad a = (Actividad) obj;
		if(this.nombre.equals(a.getNombre())) {
			return true;
		} else {
			return false;
		}
	}
	
}
