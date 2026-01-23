package model;

public class RecursoEducativo{
	// Atributos
	private String nombre;
	private String contenido;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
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

	// Metodos y funciones
	@Override
	public String toString() {
		String result = "Nombre de recurso: "+this.nombre
				+"\nContenido: "+this.contenido;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		RecursoEducativo rE = (RecursoEducativo) obj;
		if(this.instancia == rE.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}
	
}
