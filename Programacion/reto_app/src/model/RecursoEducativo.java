package model;

public class RecursoEducativo {
	// Atributos
	private int id;
	private String nombre;
	private String contenido;

	// Constructor 1
	public RecursoEducativo(int id, String nombre, String contenido) {
		this.id = id;
		this.nombre = nombre;
		this.contenido = contenido;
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

	public String getContenido() {
		return contenido;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		RecursoEducativo rE = (RecursoEducativo) obj;
		
		if(this.id == rE.id) return true;
		return false;
	}


	@Override
	public String toString() {
		String result = "ID: " + this.id
				+"\nNombre: " + this.nombre
				+"\nContenido: " + this.contenido;
		return result;
	}
	
}