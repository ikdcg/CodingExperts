package model;

public class Usuario {
	// Atributos
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	private int instancia;
	private String nombre;
	private String contrasenia;
	private boolean admin;
	

	// Constructor 1
	public Usuario(String nombre, String contrasenia) {
		instancias++;
		this.instancia = instancias;
		this.nombre = nombre;
		this.contrasenia = contrasenia;
		this.admin = false;
	}

	// Getters & setters
	public int getInstancia() {
		return instancia;
	}
	
	public static int getInstancias() {
		return instancias;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}

	public boolean isAdmin() {
		return admin;
	}

	public void setAdmin(boolean admin) {
		this.admin = admin;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		Usuario u = (Usuario) obj;
		if(this.nombre.equals(u.getNombre())) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "Nombre: \" + this.nombre"
				+"\nInstancia: " + this.instancia
				+"\nAdmin: " + this.admin;
		return result;
	}
	
}
