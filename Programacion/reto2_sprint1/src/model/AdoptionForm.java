package model;

public class AdoptionForm{
	// Atributos
	private String name;
	private String surname;
	private String email;
	private int phoneNum;
	private String address;
	private String animalName;
	private String reason;
	private int instancia;	// El valor de esta instancia
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public AdoptionForm(String name, String surname, String email, int phoneNum, String address, String animalName, String reason) {
		this.name = name;
		this.surname = surname;
		this.email = email;
		this.phoneNum = phoneNum;
		this.address = address;
		this.animalName = animalName;
		this.reason = reason;
		instancias++;
		this.instancia = instancias;
	}

	// Getters & setters
	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	public String getEmail() {
		return email;
	}

	public int getPhoneNum() {
		return phoneNum;
	}

	public String getAddress() {
		return address;
	}

	public String getAnimalName() {
		return animalName;
	}

	public String getReason() {
		return reason;
	}
	
	public static int getInstacias() {
		return instancias;
	}

	public int getInstancia() {
		return instancia;
	}

	// Metodos y funciones
	@Override
	public String toString() {
		String result = "Nombre: " + this.name
				+"\nApellido: " + this.surname
				+"\nCorreo electrónico: " + this.email
				+"\nTelefono: " + this.phoneNum
				+"\nDirección: " + this.address
				+"\nNombre de animal: " + this.animalName
				+"\nRazon: " + this.reason;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		AdoptionForm aF = (AdoptionForm) obj;
		if(this.instancia == aF.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}
	
	
	
}

