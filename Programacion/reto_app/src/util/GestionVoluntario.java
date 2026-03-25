package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.ConectorBD;

public class GestionVoluntario {
	// Constructor 1
	public GestionVoluntario() {}
	
	public boolean existeSolicitud(String dNI, int idActividad) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Volunta WHERE dni = ? AND idActividad = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, dNI);
		pst.setInt(2, idActividad);
		
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado si existe una solicitud de voluntariado del DNI \"" + dNI + "\" para la actividad con ID \"" + idActividad + "\"");
		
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
	
	public boolean enviarSolicitud(String dNI, int idActividad) throws IOException, SQLException {
		
		String query = "INSERT INTO Volunta (dni, idActividad) VALUES (?, ?)";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		
		pst.setString(1, dNI);
		pst.setInt(2, idActividad);
		
		if (pst.executeUpdate() != 0) {
			RegistroLog.escribir("Se ha creado una solicitud de voluntariado de la persona copn DNI \"" + dNI + "\" para la actividad con ID \"" + idActividad);
			pst.close();
			return true;
		}

		pst.close();
		return false;
		
	}
	
}
