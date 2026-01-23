package model;

public class ItemDonation{
	// Atributos
	private String name;
	private int minItems;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public ItemDonation(String name, int minItems) {
		this.name = name;
		this.minItems = minItems;
		instancias++;
		this.instancia = instancias;
	}

	// Getters & setters
	public String getName() {
		return name;
	}

	public int getMinItems() {
		return minItems;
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
		String result = "Nombre: "+this.name
				+"\nObjetos minimos: "+this.minItems;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		ItemDonation iD = (ItemDonation) obj;
		if(this.instancia == iD.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}
	
	
	
}
