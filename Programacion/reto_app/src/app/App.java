package app;

import java.io.IOException;
import java.sql.SQLException;

import db.ConectorBD;
import view.VistaMain;

public class App {

	public static void main(String[] args) throws IOException {
		
		// Abrimos una conexion con la BBDD
		ConectorBD.conectar();

		try {
			VistaMain.menu();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			// Cerramos la conexion con la BBDD
			ConectorBD.cerrarConexion();
		} catch (SQLException e) {
			System.out.println("Error al cerrar la conexion");
		}

	}

}
