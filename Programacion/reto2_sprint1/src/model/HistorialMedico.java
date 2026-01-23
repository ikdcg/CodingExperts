package model;

public class HistorialMedico {
	// Atributos
	private String data;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public HistorialMedico(String data) {
		this.data = data;
		instancias++;
		this.instancia = instancias;
	}
	
	// Getters & setters
		public String getData() {
		return data;
	}
		
	public void setData(String data) {
		this.data = data;
	}
	
	public int getInstancia() {
		return instancia;
	}

	public static int getInstancias() {
		return instancias;
	}

	// Metodos y funciones
	@Override
	public String toString() {
		String result = "Datos del historial medico:\n"+this.data;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		HistorialMedico hM = (HistorialMedico) obj;
		if(this.instancia == hM.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}
	
}
