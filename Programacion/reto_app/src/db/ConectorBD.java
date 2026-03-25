package db;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import util.RegistroLog;

public class ConectorBD {

	private static Connection conexion;

	public static Connection getConexion() {
		return conexion;
	}

	public static void setConexion(Connection conexion) {
		ConectorBD.conexion = conexion;
	}

	public static void conectar() throws IOException {

		try {
			// Cargamos el driver, el driver es la libreria que nos permite conectarnos a la BD
			Class.forName("com.mysql.cj.jdbc.Driver");
			RegistroLog.escribir("Se ha cargado el driver");
			//System.out.println("Driver cargado");
			try {
				// Establecemos la conexion con la BD
				// La BD se encuentra en el localhost(en mi ordenador)
				// El usuario es root y la contraseña es 1234
				// La conexion se hace a traves del puerto 3306
				// La BD se llama cine, es la que viene por defecto en MySQL
				conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/AmigosPeludos", "root", "2dam3");

				RegistroLog.escribir("Se ha establecido la conexion");
				//System.out.println("Conexion establecida");

			} catch (Exception e) {
				RegistroLog.escribir("#\tHa occurido un error en la conexion");
				System.out.println("Error en la conexion");
			}
		} catch (Exception e) {
			RegistroLog.escribir("#\tHa occurido un error en la conexion");
			System.out.println("Error en el driver");
		}
	}

	public static void cerrarConexion() throws SQLException, IOException {
		conexion.close();
		RegistroLog.escribir("Se ha cerrado la conexion");
	}

}
