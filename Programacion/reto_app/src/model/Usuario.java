package model;

public class Usuario {
	// Atributos
	private int id;
	private String nombre;
	private String contrasenia;
	private boolean admin;
	
	// Constructor
	public Usuario(int id, String nombre, String contrasenia, boolean admin) {
		this.id = id;
		this.nombre = nombre;
		this.contrasenia = contrasenia;
		this.admin = admin;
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
		try {
			if(this.id == u.getId()) return true;
		} catch (java.lang.NullPointerException e) {} // Devuelve false si u es nulo
		return false;
	}

	@Override
	public String toString() {
		String result = "Nombre: \"" + this.nombre
				+"\nInstancia: " + this.id
				+"\nAdmin: " + this.admin;
		return result;
	}
	
}
