package model;

public class Donacion {
	// Atributos
	private static int instancias = 0;
	private int instancia;
	private double valor;	// Valor en EUR
	private String nombre;
	private String mensaje;
	private String metodoPago;

	// Constructor 1
	public Donacion(double valor, String nombre, String mensaje, String metodoPago) {
		this.valor = valor;
		this.nombre = nombre;
		this.mensaje = mensaje;
		this.metodoPago = metodoPago;
		instancias++;
		this.instancia = instancias;
	}

	// Getters & setters
	public double getValor() {
		return valor;
	}
	
	public void setValor(double valor) {
		this.valor = valor;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getMetodoPago() {
		return metodoPago;
	}

	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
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
		Donacion d = (Donacion) obj;
		
		if(this.instancia == d.getInstancia()) return true;
		return false;
	}

	@Override
	public String toString() {
		String result = "ID: " + this.instancia
				+"\nIngreso: " + this.valor + "€"
				+"\nNombre: " + this.nombre
				+"\nMensaje: " + this.mensaje
				+"\nMetodo de pago: " + this.metodoPago;
		return result;
	}

}
