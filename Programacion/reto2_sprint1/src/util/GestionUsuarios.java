package util;

import java.util.ArrayList;

import model.User;

public class GestionUsuarios {
	// Atributos
	private ArrayList<User> usuarios = new ArrayList<User>();
	private ArrayList<User> historialUsuarios = new ArrayList<User>();

	// Constructor 1
	public GestionUsuarios() {}
	
	// Getters & setters
	public ArrayList<User> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(ArrayList<User> usuarios) {
		this.usuarios = usuarios;
	}

	public ArrayList<User> getHistorialUsuarios() {
		return historialUsuarios;
	}

	public void setHistorialUsuarios(ArrayList<User> historialUsuarios) {
		this.historialUsuarios = historialUsuarios;
	}

	// Metodos
	public void addUser(User user) {
		usuarios.add(user);
		historialUsuarios.add(user);
	}
	
	public void removeUser(User user) {
		usuarios.remove(user);
	}
	
}
