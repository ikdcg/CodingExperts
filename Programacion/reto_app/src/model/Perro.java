package model;

import java.util.ArrayList;

public class Perro extends Animal {
	
	// Constructor 1
	public Perro(String nombre, int edad, ArrayList<Comida> comidas, ArrayList<String> caracteristicas,
			ArrayList<String> necesidadesEspeciales, String raza) {
		super(nombre, edad, comidas, caracteristicas, necesidadesEspeciales, raza);
	}

	// Esta clase hereda los metodos de Animal
	
}
