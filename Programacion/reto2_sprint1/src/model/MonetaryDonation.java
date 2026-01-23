package model;

public class MonetaryDonation{
	// Atributos
	private double amount;
	private String paymentMethod;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public MonetaryDonation(double amount, String paymentMethod) {
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		instancias++;
		this.instancia = instancias;
	}

	// Getters & setters
	public double getAmount() {
		return amount;
	}

	public String getPaymentMethod() {
		return paymentMethod;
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
		String result = "Cantidad de donación: "+this.amount
				+"\nMetodo de pago: "+this.paymentMethod;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		MonetaryDonation mD = (MonetaryDonation) obj;
		if(this.instancia == mD.instancia) {
			return true;
		} else {
			return false;
		}
	}

}
