package model;

public class HistorialMedico {
	//Atributos
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	private int instancia;
	private Animal duenio;
	private String datos;

	// Constructor 1
	public HistorialMedico(Animal duenio, String datos) {
		this.duenio = duenio;
		this.datos = datos;
		instancias++;
		this.instancia = instancias;
	}

	// Getters & setters
	public Animal getDuenio() {
		return duenio;
	}

	public void setDuenio(Animal duenio) {
		this.duenio = duenio;
	}

	public String getDatos() {
		return datos;
	}

	public void setDatos(String datos) {
		this.datos = datos;
	}

	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	// Metodos
	@Override
	public boolean equals(Object obj) {
		HistorialMedico hM = (HistorialMedico) obj;
		
		if(this.duenio.equals(hM.getDuenio())) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "Dueño: " + this.duenio.getNombre()
				+"\nDatos: " + this.datos;
		return result;
	}
	
}
