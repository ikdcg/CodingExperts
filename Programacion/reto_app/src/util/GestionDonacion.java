package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import db.ConectorBD;

public class GestionDonacion {
	// Constructor 1
	public GestionDonacion() {}

	// Metodos
	public boolean enviarDonacion(double valor, String nombre, String mensaje, String metodoPago) throws SQLException, IOException {
		String query = "INSERT INTO Donacion (nombreDonador, valor, mensaje, metodoPago) VALUES (?, ?, ?, ?)";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		
		pst.setString(1, nombre);
		pst.setDouble(2, valor);
		pst.setString(3, mensaje);
		pst.setString(4, metodoPago);
		
		if(pst.executeUpdate() == 1) {
			// Guardamos el registro
			RegistroLog.escribir("\"" + nombre + "\" ha enviado una donacion de " + valor + " € con el metodo de pago " + metodoPago);
			
			pst.close();
			return true;
		} else {
			pst.close();
			return false;
		}
	}
	
}
