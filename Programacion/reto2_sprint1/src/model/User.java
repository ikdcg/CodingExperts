package model;

public class User {
	// Atributos
	private String name;
	private String password;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public User(String name, String password) {
		this.name = name;
		this.password = password;
		instancias++;
		this.instancia = instancias;
	}
	
	// Getters & setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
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
		String result = "Nombre: " + this.name +
				"\nContraseña: " + this.password;
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		User u = (User) obj;
		if(this.name.equals(u.getName())) {
			return true;
		}else {
			return false;
		}
	}
	
}
