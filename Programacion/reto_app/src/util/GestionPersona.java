package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.ConectorBD;

public class GestionPersona {
	// Metodos
	public boolean existePersona(String dNI) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Persona WHERE dni = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, dNI);
		
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado si existe una persona con el DNI \"" + dNI + "\"");
		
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
	
	public boolean addPersona(String dNI, String nombre, String apellidos, int telefono, String correo) throws SQLException, IOException {
		if (!this.existePersona(dNI)) {
			// Consulta
			String query = "INSERT INTO Persona (dni, nombre, apellidos, telefono, correo) VALUES (?, ?, ?, ?, ?)";
			PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
			pst.setString(1, dNI);
			pst.setString(2, nombre);
			pst.setString(3, apellidos);
			pst.setInt(4, telefono);
			pst.setString(5, correo);
			
			if(pst.executeUpdate() != 0) {
				// Guardamos el registro
				RegistroLog.escribir("Se ha guardado los datos de una nueva persona con el DNI " + dNI);
				pst.close();
				return true;
			}
			pst.close();
		}
		return false;
	}
	
	public boolean existeCliente(String dNI) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Cliente WHERE dniCliente = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, dNI);
		
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado si existe un cliente con el DNI \"" + dNI);
		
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
	
	public boolean addCliente(String dNI) throws SQLException, IOException {
		if (this.existePersona(dNI) && !this.existeCliente(dNI)) {
			// Consulta
			String query = "INSERT INTO Cliente (dniCliente) VALUES (?)";
			PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
			pst.setString(1, dNI);
			
			if(pst.executeUpdate() != 0) {
				// Guardamos el registro
				RegistroLog.escribir("La persona con DNI " + dNI + " ahora es un cliente");
				pst.close();
				return true;
			}
			pst.close();
		}
		return false;
	}
}
