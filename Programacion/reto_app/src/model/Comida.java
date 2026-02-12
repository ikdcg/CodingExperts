package model;

public class Comida {
	// Atributo
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	private int instancia;
	private String nombre;
	private double cal;	// Cantidad de kilo calorias por 100g
	private String contenidos;
	private String prov;
	private int stock;
	
	// Constructor 1
	public Comida(String nombre, int cal, String contenidos, String prov, int stock) {
		this.nombre = nombre;
		this.cal = cal;
		this.contenidos = contenidos;
		this.prov = prov;
		this.stock = stock;
		instancias++;
		this.instancia = instancias;
	}

	// Getters & setters
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public double getCal() {
		return cal;
	}
	
	public void setCal(double cal) {
		this.cal = cal;
	}
	
	public String getContenidos() {
		return contenidos;
	}
	
	public void setContenidos(String contenidos) {
		this.contenidos = contenidos;
	}
	
	public String getProv() {
		return prov;
	}
	
	public void setProv(String prov) {
		this.prov = prov;
	}
	
	public int getStock() {
		return stock;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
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
		String result = "ID: " + this.instancia
				+"\nNombre: " + this.nombre
				+"\nCalorias: " + this.cal
				+"\nContenidos: " + this.contenidos
				+"\nProveedor: " + this.prov
				+"\nStock: " + this.stock;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		Comida c = (Comida) obj;
		if(this.instancia == c.getInstancia()) return true;
		return false;
	}	
	
}
