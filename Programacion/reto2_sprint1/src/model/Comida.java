package model;

public class Comida {
	// Atributo
	private String nombre;
	private double calorias;	//Kcal por 100g
	private String contenidos;
	private int stock;
	private String proveedor;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public Comida(String nombre, int calorias, String contenidos, int stock, String proveedor) {
		this.nombre = nombre;
		this.calorias = calorias;
		this.contenidos = contenidos;
		this.stock = stock;
		this.proveedor = proveedor;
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

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public double getCalorias() {
		return calorias;
	}

	public String getContenidos() {
		return contenidos;
	}
	
	public String getProveedor() {
		return proveedor;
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
		String result = "Nombre: "+this.nombre
				+"\nCalorias: "+this.calorias
				+"\nContenidos: "+this.contenidos
				+"\nStock: "+this.stock
				+"\nProveedor: "+this.proveedor;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		Comida c = (Comida) obj;
		if(this.instancia == c.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}	
	
}
