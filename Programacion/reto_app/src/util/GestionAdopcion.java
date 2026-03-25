package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.ConectorBD;

public class GestionAdopcion {
	// Constructor 1
	public GestionAdopcion() {}

	// Metodos
	public boolean existeSolicitud(String dNI, int idAnimal) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM SolicitudAdopcion WHERE dniCliente = ? AND idAnimal = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, dNI);
		pst.setInt(2, idAnimal);
		
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado si existe una solicitud de adopcion del DNI \"" + dNI + "\" para el animal con ID \"" + idAnimal + "\"");
		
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
	
	public boolean crearSolicitud(String dNI, int idAnimal) throws IOException, SQLException {
		String query = "INSERT INTO SolicitudAdopcion (dniCliente, idAnimal) VALUES (?, ?)";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, dNI);
		pst.setInt(2, idAnimal);
		
		if (pst.executeUpdate() != 0) {
			// Guardamos el registro
			RegistroLog.escribir("Se ha creado una solicitud del " + dNI + " para adoptar al animal con ID " + idAnimal);
			pst.close();
			return true;
		}

		pst.close();
		return false;
	}
	
}
