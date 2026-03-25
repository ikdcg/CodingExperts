package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import db.ConectorBD;
import model.Actividad;

public class GestionActividad {
	
	// Metodos
	public ArrayList<Actividad> consultarActividadesDisponibles() throws SQLException, IOException {
		String query = "SELECT * FROM Actividad WHERE disp = 'Disponible'";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado los datos todos las actividades disponibles");
		
		ArrayList<Actividad> actividades = new ArrayList<>();
		
		// Comprueba si la BBDD ha devuelto algo
		if(rs.isBeforeFirst()) {
			while (rs.next()) {
				int id = rs.getInt("id");
				String nombre = rs.getString("nombre");
				boolean disp = false;
				if(rs.getString("disp").equals("Disponible")) {
					disp = true;
				}
				
				actividades.add(new Actividad(id, nombre, disp));
			}
		}
		return actividades;
	}
}
