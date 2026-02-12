package model;

public class RecursoEducativo {
	// Atributos
	private static int instancias = 0;
	private int instancia;
	private String nombre;
	private String contenido;

	// Constructor 1
	public RecursoEducativo(String nombre, String contenido) {
		this.nombre = nombre;
		this.contenido = contenido;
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

	public String getContenido() {
		return contenido;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		RecursoEducativo rE = (RecursoEducativo) obj;
		
		if(this.instancia == rE.instancia) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "ID: " + this.instancia
				+"\nNombre: " + this.nombre
				+"\nContenido: " + this.contenido;
		return result;
	}
	
}