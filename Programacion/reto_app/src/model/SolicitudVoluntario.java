package model;

public class SolicitudVoluntario {
	// Atributos
	private static int instancias = 0;
	private int instancia;
	private String nombre;
	private String apellido;
	private String email;
	private int telefono;
	private String actividad;
	private String disponibilidad;
	private String razon;
	
	// Constructor
	public SolicitudVoluntario(String nombre, String apellido, String email, int telefono, String actividad, String disponibilidad, String razon) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
		this.telefono = telefono;
		this.actividad = actividad;
		this.disponibilidad = disponibilidad;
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

	public String getActividad() {
		return actividad;
	}

	public String getDisponibilidad() {
		return disponibilidad;
	}

	public String getRazon() {
		return razon;
	}

	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	// Métodos
	@Override
	public String toString() {
		String result = "Nombre: "+this.nombre
				+"\nApellido: "+this.apellido
				+"\nCorreo electrónico: "+this.email
				+"\nTelefono: "+this.telefono
				+"\nActividad: "+this.actividad
				+"\nDisponibilidad: "+this.disponibilidad
				+"\nRazon: "+this.razon;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		SolicitudVoluntario sV = (SolicitudVoluntario) obj;
		return this.instancia == sV.getInstancia();
	}
}