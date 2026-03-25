package model;

public class Persona {
	// Atributos
	private String dni;
	private String nombre;
	private String apellidos;
	private int telefono;
	private String correo;
	
	// Constructor 1
	public Persona(String dni, String nombre, String apellidos, int telefono, String correo) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
		this.correo = correo;
	}

	// Getters & setters
	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		Persona p = (Persona) obj;
		if (this.dni.equals(p.getDni())) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "DNI: " + this.dni
				+ "Nombre: " + this.nombre
				+ "Apellidos: " + this.apellidos
				+ "Telefono: " + this.telefono
				+ "Correo electronico: " + this.correo;
		return result;
	}
	
}
