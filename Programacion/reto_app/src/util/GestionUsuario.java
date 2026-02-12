package util;

import java.util.ArrayList;

import model.Usuario;

public class GestionUsuario {
	// Atributos
	private ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
	private ArrayList<Usuario> historialUsuarios = new ArrayList<Usuario>();

	// Constructor 1
	public GestionUsuario() {}
	
	// Getters & setters
	public ArrayList<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(ArrayList<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public ArrayList<Usuario> getHistorialUsuarios() {
		return historialUsuarios;
	}

	public void setHistorialUsuarios(ArrayList<Usuario> historialUsuarios) {
		this.historialUsuarios = historialUsuarios;
	}

	// Metodos
	public void addUsuario(Usuario usuario) {
		usuarios.add(usuario);
		historialUsuarios.add(usuario);
	}
	
	public void removeUsuario(Usuario usuario) {
		usuarios.remove(usuario);
	}
	
}
