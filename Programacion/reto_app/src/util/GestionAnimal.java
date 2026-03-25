package util;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

import db.ConectorBD;
import model.Animal;
import model.Gato;
import model.Huron;
import model.Perro;

public class GestionAnimal {
	
	// Constructor 1
	public GestionAnimal() {}

	// Metodos
	public ArrayList<Animal> selectPerros() throws SQLException, IOException {
		String query = "SELECT id, nombre, edad, peso, caract, necEsp, disp FROM Animal WHERE raza = 'Perro'";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado todos los atributos de las filas con la raza \"Perro\" de la tabla \"Animal\"");

		ArrayList<Animal> tablaPerros = new ArrayList<>();
		while (rs.next()) {
			Perro p = new Perro();
			p.setId(rs.getInt("id"));
			p.setNombre(rs.getString("nombre"));
			p.setEdad(rs.getInt("edad"));
			p.setPeso(rs.getDouble("peso"));
			String[] caract = rs.getString("caract").split("\n");
			p.setCaracteristicas(new ArrayList<String>(Arrays.asList(caract)));
			String[] necEsp = rs.getString("necEsp").split("\n");
			p.setNecesidadesEspeciales(new ArrayList<String>(Arrays.asList(necEsp)));
			if(rs.getString("disp").equals("Disponible")) {
				p.setDisp(true);
			} else {
				p.setDisp(false);
			}
			
			tablaPerros.add(p);
		}
		
		rs.close();
		pst.close();
		return tablaPerros;
	}

	public ArrayList<Animal> selectGatos() throws SQLException, IOException {
		String query = "SELECT id, nombre, edad, peso, caract, necEsp, disp FROM Animal WHERE raza = 'Gato'";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado todos los atributos de las filas con la raza \"Gato\" de la tabla \"Animal\"");

		ArrayList<Animal> tablaGatos = new ArrayList<>();
		while (rs.next()) {
			Gato g = new Gato();
			g.setId(rs.getInt("id"));
			g.setNombre(rs.getString("nombre"));
			g.setEdad(rs.getInt("edad"));
			g.setPeso(rs.getDouble("peso"));
			String[] caract = rs.getString("caract").split("\n");
			g.setCaracteristicas(new ArrayList<String>(Arrays.asList(caract)));
			String[] necEsp = rs.getString("necEsp").split("\n");
			g.setNecesidadesEspeciales(new ArrayList<String>(Arrays.asList(necEsp)));
			if(rs.getString("disp").equals("Disponible")) {
				g.setDisp(true);
			} else {
				g.setDisp(false);
			}
			
			tablaGatos.add(g);
		}
		
		rs.close();
		pst.close();
		return tablaGatos;
	}

	public ArrayList<Animal> selectHurones() throws SQLException, IOException {
		String query = "SELECT id, nombre, edad, peso, caract, necEsp, disp FROM Animal WHERE raza = 'Huron'";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		ResultSet rs = pst.executeQuery();

		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado todos los atributos de las filas con la raza \"Huron\" de la tabla \"Animal\"");
		
		ArrayList<Animal> tablaHurones = new ArrayList<>();
		while (rs.next()) {
			Huron h = new Huron();
			h.setId(rs.getInt("id"));
			h.setNombre(rs.getString("nombre"));
			h.setEdad(rs.getInt("edad"));
			h.setPeso(rs.getDouble("peso"));
			String[] caract = rs.getString("caract").split("\n");
			h.setCaracteristicas(new ArrayList<String>(Arrays.asList(caract)));
			String[] necEsp = rs.getString("necEsp").split("\n");
			h.setNecesidadesEspeciales(new ArrayList<String>(Arrays.asList(necEsp)));
			if(rs.getString("disp").equals("Disponible")) {
				h.setDisp(true);
			} else {
				h.setDisp(false);
			}
			
			tablaHurones.add(h);
		}
		
		rs.close();
		pst.close();
		return tablaHurones;
	}
	
	// Comprueba si un animal existe en la BBDD
	public boolean existeAnimal(String nombre) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Animal WHERE nombre = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nombre);
		
		ResultSet rs = pst.executeQuery();
		
		// Guardamos el registro
		RegistroLog.escribir("Se ha consultado si la tabla \"Animal\" contiene una fila con el nombre \"" + nombre + "\"");
		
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
	
	public Animal getAnimal(String nombre) throws SQLException, IOException {
		// Consulta
		String query = "SELECT * FROM Animal WHERE nombre = ?";
		PreparedStatement pst = ConectorBD.getConexion().prepareStatement(query);
		pst.setString(1, nombre);
		
		ResultSet rs = pst.executeQuery();
		// Guardamos el registro
		
		Animal a = null;
		
		// Conprueba si la BBDD ha devuelto algo
		if(rs.isBeforeFirst()) {
			while (rs.next()) {
				a = new Animal();
				a.setId(rs.getInt("id"));
				a.setNombre(rs.getString("nombre"));
				a.setEdad(rs.getInt("edad"));
				a.setPeso(rs.getDouble("peso"));
				String[] caract = rs.getString("caract").split("\n");
				a.setCaracteristicas(new ArrayList<String>(Arrays.asList(caract)));
				String[] necEsp = rs.getString("necEsp").split("\n");
				a.setNecesidadesEspeciales(new ArrayList<String>(Arrays.asList(necEsp)));
				if(rs.getString("disp").equals("Disponible")) {
					a.setDisp(true);
				} else {
					a.setDisp(false);
				}
			}
			RegistroLog.escribir("Se ha creado una instancia del animal \"" + nombre + "\"");
		}
		
		rs.close();
		pst.close();
		return a;
	}
	
}
