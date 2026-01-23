package model;

public class VoluntaryForm {
	// Atributos
	private String name;
	private String surname;
	private String email;
	private int phoneNum;
	private String activity;
	private String availability;
	private String reason;
	private int instancia;
	
	private static int instancias = 0;	// Contador de cuantas veces se ha instanciado la clase
	
	// Constructor 1
	public VoluntaryForm(String name, String surname, String email, int phoneNum, String activity, String availability, String reason) {
		this.name = name;
		this.surname = surname;
		this.email = email;
		this.phoneNum = phoneNum;
		this.activity = activity;
		this.availability = availability;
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

	public String getActivity() {
		return activity;
	}

	public String getAvailability() {
		return availability;
	}

	public String getReason() {
		return reason;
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
				+"\nApellido: "+this.surname
				+"\nCorreo electrónico: "+this.email
				+"\nTelefono: "+this.phoneNum
				+"\nAvtividad: "+this.activity
				+"\nDisponibilidad: "+this.availability
				+"\nRazon: "+this.reason;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		VoluntaryForm vF = (VoluntaryForm) obj;
		if(this.instancia == vF.getInstancia()) {
			return true;
		} else {
			return false;
		}
	}
	
	
	
}
