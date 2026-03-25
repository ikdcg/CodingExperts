package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import db.ConectorBD;
import model.RecursoEducativo;

public class GestionRecursoEducativo {
	// Constructor 1
	public GestionRecursoEducativo() {}

	// Metodos
	public ArrayList<RecursoEducativo> consultarRecursos() throws SQLException, IOException {
		String query = "SELECT * FROM RecursoEducativo";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado todos los datos de todos los recursos educativos");

		ArrayList<RecursoEducativo> tablaRE = new ArrayList<>();
		while (rs.next()) {
			int id = rs.getInt("id");
			String titulo = rs.getString("titulo");
			String contenido = rs.getString("contenido");
			
			tablaRE.add(new RecursoEducativo(id, titulo, contenido));
		}
		
		rs.close();
		pst.close();
		return tablaRE;
	}
}
