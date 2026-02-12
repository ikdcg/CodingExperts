package model;

public class SolicitudAdopcion{
	// Atributos
	private static int instancias = 0;	
	private int instancia;
	private String nombre;
	private String apellido;
	private String email;
	private int telefono;
	private String direccion;
	private String nombreAnimal;
	private String razon;
	
	// Constructor
	public SolicitudAdopcion(String nombre, String apellido, String email, int telefono, String direccion, String nombreAnimal, String razon) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
		this.telefono = telefono;
		this.direccion = direccion;
		this.nombreAnimal = nombreAnimal;
		this.razon = razon;
		instancias++;
		this.instancia = instancias;
	}

	// Getters
	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public String getEmail() {
		return email;
	}

	public int getTelefono() {
		return telefono;
	}

	public String getDireccion() {
		return direccion;
	}

	public String getNombreAnimal() {
		return nombreAnimal;
	}

	public String getRazon() {
		return razon;
	}
	
	public static int getInstacias() {
		return instancias;
	}

	public int getInstancia() {
		return instancia;
	}

	// Métodos
	@Override
	public String toString() {
		String result = "Nombre: " + this.nombre
				+"\nApellido: " + this.apellido
				+"\nCorreo electrónico: " + this.email
				+"\nTelefono: " + this.telefono
				+"\nDirección: " + this.direccion
				+"\nNombre de animal: " + this.nombreAnimal
				+"\nRazon: " + this.razon;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		SolicitudAdopcion sA = (SolicitudAdopcion) obj;
		return this.instancia == sA.getInstancia();
	}
}
