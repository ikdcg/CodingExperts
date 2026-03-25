package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import db.ConectorBD;
import model.Usuario;

public class GestionUsuario {

	// Metodos
	
	// Añadir un nuevo usuario a la BBDD
	public boolean addUsuario(String nombre, String contrasenia) throws SQLException, IOException {
		// Consulta
		String query = "INSERT INTO Usuario (nombre, contrasenia) VALUES (?, ?)";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nombre);
		pst.setString(2, contrasenia);
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		
		query = "INSERT INTO HistorialUsuario (id, nombre) VALUES (DEFAULT, ?)";
		pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nombre);
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		RegistroLog.escribir("Se ha creado el usuario " + nombre + ".");
		pst.close();
		return true;
	}
	
	public boolean removeUsuario(Usuario usuario) throws SQLException, IOException {
		// Consulta
		String query = "DELETE FROM Usuario WHERE id = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setInt(1, usuario.getId());
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		
		query = "UPDATE HistorialUsuario SET eliminado = true WHERE id = ?";
		pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setInt(1, usuario.getId());
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		RegistroLog.escribir("Se ha eliminado el usuario \"" + usuario.getNombre() + "\"");
		pst.close();
		return true;
	}

	// Busca y devuelve el usuario utilizando su nombre
	public Usuario getUsuario(String nombre) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Usuario WHERE nombre = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nombre);
		
		ResultSet rs = pst.executeQuery();
		
		Usuario u = null;
		
		// Conprueba si la BBDD ha devuelto algo
		if(rs.isBeforeFirst()) {
			while (rs.next()) {
				u = new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("contrasenia"), rs.getBoolean("esAdmin"));
			}
			RegistroLog.escribir("Se ha creado una instancia del usuario \"" + nombre + "\"");
		}
		
		rs.close();
		pst.close();
		return u;
	}
	
	// Comprueba si un usuario existe en la BBDD
	public boolean existeUsuario(String nombre) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Usuario WHERE nombre = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nombre);
		
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado si el usuario \"" + nombre + "\" existe");
		
		// Conprueba si la BBDD ha devuelto algo
		if(rs.isBeforeFirst()) {
			rs.close();
			pst.close();
			return true;
		}
		
		rs.close();
		pst.close();
		return false;
	}

	public boolean updateNombre(String nuevoNombre, int id) throws SQLException, IOException {
		// Consulta
		String query = "UPDATE Usuario SET nombre = ? WHERE id = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nuevoNombre);
		pst.setInt(2, id);
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		
		query = "UPDATE HistorialUsuario SET nombre = ? WHERE id = ?";
		pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nuevoNombre);
		pst.setInt(2, id);
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		
		RegistroLog.escribir("Se ha actualizado el nombre del usuario con ID " + id);
		pst.close();
		return true;
	}
	
	public boolean updateContrasenia(String nuevaContrasenia, int id) throws SQLException, IOException {
		// Consulta
		String query = "UPDATE Usuario SET contrasenia = ? WHERE id = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nuevaContrasenia);
		pst.setInt(2, id);
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		RegistroLog.escribir("Se ha actualizado la contraseña del usuario con ID " + id);
		pst.close();
		return true;
	}

	public boolean updateAdmin(boolean admin, int id) throws SQLException, IOException {
		String query = "UPDATE Usuario SET esAdmin = ? WHERE id = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setBoolean(1, admin);
		pst.setInt(2, id);
		
		if (pst.executeUpdate() == 0) {
			pst.close();
			return false;
		}
		
		if (admin == true) {
			RegistroLog.escribir("Se han concedido permisos de administrador al usuario con ID " + id);
		} else {
			RegistroLog.escribir("Se han quitado los permisos de administrador del usuario con ID " + id);
		}
		pst.close();
		return true;
	}
	
	public ArrayList<Usuario> selectUsuarios() throws SQLException, IOException {
		String query = "SELECT * FROM Usuario";
		Statement st = ConectorBD.getConexion().createStatement();
		ResultSet rs = st.executeQuery(query);

		ArrayList<Usuario> tablaUsuarios = new ArrayList<>();
		while (rs.next()) {
			int id = rs.getInt("id");
			String nombre = rs.getString("nombre");
			boolean admin = rs.getBoolean("esAdmin");
			
			// No guardamos o mostramos las contrasenias de los usuarios por motivos de privacidad y seguridad
			tablaUsuarios.add(new Usuario(id, nombre, null, admin));
		}
		
		RegistroLog.escribir("Se ha consultado los datos todos los usuarios");
		rs.close();
		st.close();
		return tablaUsuarios;
	}

	public ArrayList<Usuario> selectHistorialUsuarios() throws SQLException, IOException {
		String query = "SELECT * FROM HistorialUsuario";
		Statement st = ConectorBD.getConexion().createStatement();
		ResultSet rs = st.executeQuery(query);

		ArrayList<Usuario> tablaHistorialUsuarios = new ArrayList<>();
		while (rs.next()) {
			int id = rs.getInt("id");
			String nombre = rs.getString("nombre");
			// Utilizamos el atributo admin para diferenciar si esta eliminado de la BBDD
			boolean admin = false;
			if(rs.getBoolean("eliminado") == true) {
				admin = true;
			}
			
			// No guardamos o mostramos las contrasenias de los usuarios por motivos de privacidad y seguridad
			tablaHistorialUsuarios.add(new Usuario(id, nombre, null, admin));
		}
		
		RegistroLog.escribir("Se ha consultado los datos todos los usuarios del historial");
		rs.close();
		st.close();
		return tablaHistorialUsuarios;
	}

}
