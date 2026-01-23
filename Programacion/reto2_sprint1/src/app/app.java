package app;

import java.util.Scanner;

import model.AdoptionForm;
import model.Gato;
import model.Huron;
import model.MonetaryDonation;
import model.Perro;
import model.User;
import model.VoluntaryForm;
import util.GestionAdopciones;
import util.GestionAnimales;
import util.GestionDonaciones;
import util.GestionRecursosEducativos;
import util.GestionUsuarios;
import util.GestionVoluntaryForms;

public class App {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // Instanciamos Scanner
		
		// Gestiones
		GestionAnimales gani = new GestionAnimales();
		GestionUsuarios gu = new GestionUsuarios();
		GestionAdopciones gado = new GestionAdopciones();
		GestionDonaciones gd = new GestionDonaciones();
		GestionRecursosEducativos gre = new GestionRecursosEducativos();
		GestionVoluntaryForms gv = new GestionVoluntaryForms();
		
		// Variables
		User usuario = null;
		
		// Programa
		int opcion = -1;	// Si es 0 se cierra el programa
		do {
			if(usuario != null) {
				System.out.println("USUARIO: " + usuario.getName());
			}
			mostrarMenu();
			
			// Recibir la opcion del usuario
			System.out.print(">> ");
			try {
				opcion = sc.nextInt();
				sc.nextLine();
			} catch (Exception e) {
				sc.nextLine();
				System.out.println("[ERROR]\tEl menu solo puede recibir numeros enteros.\n");
			}
			
			switch (opcion) {
			case 1:
				usuario = crearCuenta(gu, sc);
				break;
			case 2:
				usuario = iniciarSesion(gu, sc);
				break;
			case 3:
				menuCatalogo(gani, sc);
				break;
			case 4:
				formAdopcion(gado, sc);
				break;
			case 5:
				formVoluntario(gv, sc);
				break;
			case 6:
				formDonacion(gd, sc);
				break;
			case 7:
				menuRE(gre, sc);
				break;
			case 0:
				System.out.println("Cerrando programa...");
				break;
			case -1:
				break;
			default:
				System.out.println("[ERROR]\tLa opcion \"" + opcion + "\" no existe.\n");
			}
		} while(opcion != 0);
		
		sc.close();
	}

	private static void mostrarMenu() {
		System.out.println(
				"--------[ MENU ]--------\n\n" +
				"1 : Crear una nueva cuenta\n" +
				"2 : Iniciar sesion\n" +
				"3 : Catalogo de animales\n" +
				"4 : Adoptar a un animal\n" +
				"5 : Servicio de voluntariado\n" +
				"6 : Hacer una donacion\n" +
				"7 : Recursos Educativos\n" +
				"0 : Salir\n");
	}

	private static User crearCuenta(GestionUsuarios gu, Scanner sc) {
		System.out.print("Introduce un nombre de usuario: ");
		String uNombre = sc.nextLine().trim();
		
		if(gu.getUsuarios().contains(new User(uNombre, null))) {
			System.out.println("[ERROR]\tEl usuario \"" + uNombre + "\" ya existe.");
		} else {
			System.out.print("Introduce una conrtaseña: ");
			String uContrasenia = sc.nextLine();
			
			User uNuevo = new User(uNombre, uContrasenia);
			gu.addUser(uNuevo);
			
			System.out.println("El usuario \"" + uNombre + "\" ha sido creado.");
			int indice = gu.getUsuarios().size()-1;
			return gu.getUsuarios().get(indice);
		}
		return null;
	}
	
	private static User iniciarSesion(GestionUsuarios gu, Scanner sc) {
		System.out.print("Nombre de usuario: ");
		String uNombre = sc.nextLine().trim();
		
		if(gu.getUsuarios().contains(new User(uNombre, null))) {
			System.out.println("Contraseña: ");
			String uContrasenia = sc.nextLine();
			
			int indice = gu.getUsuarios().indexOf(new User(uNombre, uContrasenia));
			
			if(gu.getUsuarios().get(indice).getPassword().equals(uContrasenia)) {
				return gu.getUsuarios().get(indice);
			} else {
				System.out.println("[ERROR]\tLa contraseña es incorrecta.");
			}
		} else {
			System.out.println("[ERROR]\tEl usuario \"" + uNombre + "\" no existe.");
		}
		return null;
	}

	private static void menuCatalogo(GestionAnimales gani, Scanner sc) {
		// Datos de ejemplo:
					gani.addPerro(new Perro("Max", 3, "Labrador", "Juguetón, amigable con niños", "Ninguna"));
					gani.addPerro(new Perro("Rocky", 5, "Pastor Alemán", "Protector, entrenado", "Ejercicio moderado"));
					gani.addPerro(new Perro("Luna", 2, "Beagle", "Energética, le gusta correr", "Espacio para jugar"));
					gani.addGato(new Gato("Max", 3, "Labrador", "Juguetón, amigable con niños", "Ninguna"));
					gani.addGato(new Gato("Rocky", 5, "Pastor Alemán", "Protector, entrenado", "Ejercicio moderado"));
					gani.addGato(new Gato("Luna", 2, "Beagle", "Energética, le gusta correr", "Espacio para jugar"));
					gani.addHuron(new Huron("Max", 3, "Labrador", "Juguetón, amigable con niños", "Ninguna"));
					gani.addHuron(new Huron("Rocky", 5, "Pastor Alemán", "Protector, entrenado", "Ejercicio moderado"));
					gani.addHuron(new Huron("Luna", 2, "Beagle", "Energética, le gusta correr", "Espacio para jugar"));
		
		int opcion = -1;
		do {
			System.out.println(
					"\n--------[ CATALOGO DE ANIMALES ]--------\n\n" + 
					"1 : Perros\n" +
					"2 : Gatos\n" +
					"3 : Hurónes\n" +
					"0 : Salir\n");
			
			System.out.print(">> ");
			try {
				opcion = sc.nextInt();
				sc.nextLine();
			} catch (Exception e) {
				sc.nextLine();
				System.out.println("[ERROR]\tEl menu solo puede recibir numeros enteros.\n");
			}		
			
			switch (opcion) {
			case 1:
				System.out.println("--------[ CATALOGO DE PERROS]--------\n" +
							"[Nombre][Años]\t[Raza]\t\t[Caracteristicas]\t\t[Necesidades especiales]");
				
				for(int i=0; i<gani.getPerros().size(); i++) {
					Perro p = gani.getPerros().get(i);
					System.out.println(p.getName() + "\t" + p.getAge() + "\t" + p.getBreed() + "\t" + p.getCaracteristics() + "\t\t" + p.getSpecialNeeds());
				}
				break;
				
			case 2:
				System.out.println("--------[ CATALOGO DE GATOS]--------\n" +
							"[Nombre][Años]\t[Raza]\t\t[Caracteristicas]\t\t[Necesidades especiales]");
				
				for(int i=0; i<gani.getGatos().size(); i++) {
					Gato g = gani.getGatos().get(i);
					System.out.println(g.getName() + "\t" + g.getAge() + "\t" + g.getBreed() + "\t" + g.getCaracteristics() + "\t\t" + g.getSpecialNeeds());
				}
				break;
			case 3:
				System.out.println("--------[ CATALOGO DE HURÓNES]--------\n" +
							"[Nombre][Años]\t[Raza]\t\t[Caracteristicas]\t\t[Necesidades especiales]");
				
				for(int i=0; i<gani.getHurones().size(); i++) {
					Huron h = gani.getHurones().get(i);
					System.out.println(h.getName() + "\t" + h.getAge() + "\t" + h.getBreed() + "\t" + h.getCaracteristics() + "\t\t" + h.getSpecialNeeds());
				}
				break;
			case -1:
				break;
			case 0:
				break;
			default:
				System.out.println("[ERROR]\tLa opcion \"" + opcion + "\" no existe.\n");
				break;
			}
		} while(opcion != 0);
		
	}

	private static void formAdopcion(GestionAdopciones gado, Scanner sc) {
		String nombre = null;
		String apellido = null;
		String direccion = null;
		String email = null;
		int telefono = 0;
		String nombreAnimal = null;
		String razon = null;
		
		// Recogemos las respuestas del usuario
		System.out.println("[SOLICITUD DE ADOPCIÓN]");
        System.out.print("Nombre: ");
        nombre = sc.nextLine();
        
        System.out.print("Apellido: ");
        apellido = sc.nextLine();
        
        System.out.print("Dirección: ");
        direccion = sc.nextLine();
        
        System.out.print("Correo electronico: ");
        email = sc.nextLine();

        System.out.print("Telefono: ");
        telefono = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Nombre del animal que deseas adoptar: ");
        nombreAnimal = sc.nextLine();

        System.out.print("¿Por qué deseas adoptar a este animal en especial?: ");
        razon = sc.nextLine();
        
        gado.addAdopcion(new AdoptionForm(nombre, apellido, email, telefono, direccion, nombreAnimal, razon));
        System.out.println("Sus respuestas han sido guardadas.");
	}

	private static void formVoluntario(GestionVoluntaryForms gv, Scanner sc) {
		String nombre = null;
		String apellido = null;
		String email = null;
		int telefono = 0;
		String actividad = null;
		String disponibilidad = null;
		String razon = null;
		
		System.out.print("[FORMULARIO DE SERVICIO DE VOLUNTARIADO]\nNombre: ");
		nombre = sc.nextLine();

        System.out.print("Ingrese su apellido: ");
        apellido = sc.nextLine();

	    System.out.print("Correo electronico: ");
	    email = sc.nextLine();
        
        System.out.print("Numero de telefono: ");
        telefono = sc.nextInt();
        sc.nextLine();
        
        for (boolean salir=false; salir==false;) {
        	System.out.print("¿En qué actividad te gustaría participar?"
        			+ "\n1. Paseadores"
        			+ "\n2. Cuidadores en Refugios"
        			+ "\n3. Entrenadores de perros"
        			+ "\n4. Voluntarios de Rescate"
        			+ "\n5. Voluntarios de difusión y adopción"
        			+ "\nSeleccione el número de la actividad que desea hacer: ");
			int opcion = sc.nextInt();
			sc.nextLine();
			
			switch (opcion) {
			case 1:
				actividad = "Paseadores";
				salir = true;
				break;
			case 2:
				actividad = "Cuidadores en Refugios";
				salir = true;
				break;
			case 3:
				actividad = "Entrenadores de perros";
				salir = true;
				break;
			case 4:
				actividad = "Voluntarios de Rescate";
				salir = true;
				break;
			case 5:
				actividad = "Voluntarios de difusión y adopción";
				salir = true;
				break;
			default:
				System.out.println("[ERROR]\tEsa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.\n");
				break;
			}
        }
        
        for (boolean salir=false; salir==false;) {
        	System.out.print("¿Cuando puedes participar?"
        			+ "\n1. Fines de semana"
        			+ "\n2. Entre semana"
        			+ "\nSeleccione su disponibilidad: ");
			int opcion = sc.nextInt();
			
			switch (opcion) {
			case 1:
				disponibilidad = "Fines de semana";
				salir = true;
				break;
			case 2:
				disponibilidad = "Entre semana";
				salir = true;
				break;
			default:
				System.out.println("[ERROR]\tEsa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.\n");
				break;
			}
        }
        
        System.out.println("¿Por qué deseas ser Voluntario?");
        razon = sc.nextLine();
        
        gv.addVoluntaryForm(new VoluntaryForm(nombre, apellido, email, telefono, actividad, disponibilidad, razon));
        System.out.println("Sus respuestas han sido guardadas.");
		
	}

	private static void formDonacion(GestionDonaciones gd, Scanner sc) {
		int valor = 0;
		String metodoPago = null;
		
        for (boolean salir=false; salir==false;) {
        	System.out.print("Cantidad de donacion: "); 
            int cantDonacion = sc.nextInt();
    		sc.nextLine();
            
            if (cantDonacion < 0) {
            	System.out.println("ERROR: El valor debe ser mayor que 0.");
            } else {
            	valor = cantDonacion;
            	salir = true;
            }
        }
        
        for (boolean salir=false; salir==false;) {
        	System.out.print("Métodos de pago:\n1. Tarjeta\n2. PayPal\n3. Transferencia\nSelecciona una opcion: ");
			int input = sc.nextInt();
			sc.nextLine();
			
			switch (input) {
			case 1:
				metodoPago = "Targeta";
				salir = true;
				break;
			case 2:
				metodoPago = "PayPal";
				salir = true;
				break;
			case 3:
				metodoPago = "Transferencia";
				salir = true;
				break;
			default:
				System.out.println("[ERROR]\tEsa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.\n");
				break;
			}
        }
        gd.addMonetaryDonation(new MonetaryDonation(valor, metodoPago));
        System.out.println("¡Muchas gracias por su donación!");
	}

	private static void menuRE(GestionRecursosEducativos gre, Scanner sc) {
				
		for (boolean salir=false; salir==false;) {
			System.out.print("[Recursos Educativos]\n"
					+ "\n1 : Cuidado Responsable de Mascotas"
					+ "\n2 : La Esterilización"
					+ "\n3 : Prevención del Maltrato Animal"
					+ "\n0 : Volver al Menu Principal"
					+ "\nIntroduce el numero del recurso que quieres abrir:");
			int opcion = sc.nextInt();
			
			switch (opcion) {
			case 1: // Cuidado Responsable de Mascotas
				System.out.println("\n[Cuidado Responsable de Mascotas]\n\nTener una mascota es una gran responsabilidad que requiere compromiso, dedicación y cariño. No basta con darle comida y un lugar para dormir; es fundamental cuidar su salud física y emocional para que tenga una vida plena y feliz.\n\nUna alimentación adecuada y equilibrada es básica para mantener a la mascota sana. Además, debe contar siempre con agua limpia y fresca, especialmente en días calurosos. La dieta debe ajustarse según la edad, tamaño y necesidades específicas de cada animal.\n\nEl seguimiento veterinario es indispensable. Vacunas, desparasitaciones y chequeos periódicos previenen enfermedades y detectan problemas a tiempo. También es importante considerar la esterilización para evitar camadas no deseadas y promover la salud del animal.\n\nEl ejercicio diario y la estimulación mental son esenciales para su bienestar. Paseos, juegos y actividades adecuadas a su especie evitan el estrés y comportamientos destructivos, fortaleciendo además el vínculo con su dueño.\n\nLa higiene regular, que incluye baños, corte de uñas y limpieza de sus espacios, ayuda a prevenir enfermedades y mantiene al animal cómodo. Cuidar su entorno también es parte del respeto y la responsabilidad.\n\nLas mascotas necesitan atención emocional y respeto. Debemos aprender a interpretar sus señales para evitar ansiedad o miedo, y nunca recurrir a castigos físicos, que solo dañan la confianza y el bienestar del animal.\n\nLa educación y la paciencia son claves para enseñar normas de convivencia, evitando problemas y facilitando una relación armoniosa. La identificación, como un collar o microchip, es vital para su seguridad en caso de pérdida.\n\nAntes de adoptar, es fundamental evaluar si se puede asumir el compromiso a largo plazo, ya que una mascota depende completamente de sus dueños durante toda su vida. Abandonar nunca es una opción responsable.\n\nEn definitiva, el cuidado responsable implica amor, respeto y dedicación para asegurar que las mascotas tengan una vida digna y feliz, y así construir juntos una sociedad más compasiva.");
				break;
			
			case 2: //La Esterilizacion
				System.out.println("\n[La Esterilizacion]\n\nLa esterilización de mascotas es un procedimiento veterinario que consiste en la intervención quirúrgica para evitar la reproducción de los animales. En el caso de las hembras se realiza mediante la ovariohisterectomía (extirpación de ovarios y útero), mientras que en los machos se practica la orquiectomía (extirpación de testículos).\n\nUno de los principales beneficios de la esterilización es la reducción de la sobrepoblación animal. Cada año, millones de perros y gatos terminan en refugios o en la calle debido a la falta de hogares responsables. Evitar camadas no deseadas contribuye a disminuir este problema social y de bienestar animal.\n\nAdemás de controlar la natalidad, la esterilización previene diversas enfermedades. En las hembras reduce significativamente el riesgo de tumores mamarios y elimina la posibilidad de infecciones uterinas graves como la piómetra. En los machos, disminuye la incidencia de cáncer testicular y problemas de próstata.\n\nEl procedimiento también tiene un impacto positivo en el comportamiento. En muchos casos, los animales esterilizados son menos propensos a la agresividad, a las fugas en busca de pareja y al marcaje con orina, lo que facilita la convivencia dentro del hogar.\n\nEs importante destacar que la cirugía no cambia la personalidad de la mascota, solo ayuda a estabilizar ciertos comportamientos asociados al instinto reproductivo. El cariño, la energía y el vínculo con sus dueños permanecen intactos.\n\nExisten mitos comunes que desmotivan a algunas personas a optar por la esterilización. Por ejemplo, no es cierto que los animales necesiten tener al menos una camada para estar sanos, ni que inevitablemente engorden después de la cirugía. Con una dieta equilibrada y ejercicio, pueden mantenerse en óptima condición física.\n\nEl momento ideal para esterilizar depende de la especie, raza y estado de salud del animal, pero los veterinarios suelen recomendarlo a una edad temprana, antes del primer celo en hembras y alrededor de los 6 a 8 meses en machos.\n\nEl procedimiento, aunque es una cirugía mayor, se considera seguro cuando lo realiza un profesional veterinario en un entorno adecuado. La recuperación suele ser rápida, con unos pocos días de reposo y cuidados básicos postoperatorios.\n\nEsterilizar a una mascota es un acto de responsabilidad y amor. No solo se protege la salud del animal, sino que también se contribuye a una sociedad más compasiva, con menos abandono y sufrimiento.\n\nEn conclusión, la esterilización es una herramienta fundamental para garantizar el bienestar de los animales de compañía y para fomentar una tenencia responsable. Informarse y tomar la decisión consciente de esterilizar es una de las mejores formas de cuidar a nuestras mascotas.");
				break;
			
			case 3: // Prevencion del Maltrato Animal
				System.out.println("\n[Prevencion del Maltrato Animal]\n\nLa prevención del maltrato animal es un tema esencial para garantizar el bienestar de todas las especies que conviven con los seres humanos. Se entiende como maltrato no solo la violencia física, sino también el abandono, la negligencia en cuidados básicos, la explotación y cualquier acción que cause sufrimiento innecesario a los animales.\n\nUno de los primeros pasos para prevenirlo es la educación y concienciación. Desde temprana edad, es importante enseñar a niños y jóvenes el valor del respeto hacia los animales, fomentando la empatía y la responsabilidad. Una sociedad consciente es menos propensa a tolerar el maltrato.\n\nLa tenencia responsable de mascotas es otra medida clave. Esto implica brindar alimento adecuado, atención veterinaria, espacio apropiado, compañía y, en general, satisfacer las necesidades físicas y emocionales del animal. Una mascota no es un objeto ni un entretenimiento pasajero, sino un ser vivo dependiente de nuestros cuidados.\n\nAsimismo, la esterilización contribuye indirectamente a prevenir el maltrato, ya que ayuda a controlar la sobrepoblación. Muchos animales terminan abandonados en las calles o en refugios porque nacen más crías de las que pueden ser adoptadas, y esta situación los expone al hambre, las enfermedades y la violencia.\n\nLas leyes y normativas de protección animal cumplen un papel fundamental. Contar con marcos legales claros que sancionen el maltrato y el abandono envía un mensaje contundente a la sociedad. Además, es necesario que estas leyes se acompañen de vigilancia, denuncias y aplicación efectiva de sanciones.\n\nLa colaboración con organizaciones de protección animal también es una forma de prevenir el maltrato. Estas entidades rescatan, rehabilitan y promueven la adopción responsable, además de realizar campañas educativas. Apoyarlas con voluntariado o donaciones fortalece su capacidad de acción.\n\nOtro aspecto importante es aprender a reconocer y denunciar casos de maltrato. Si un ciudadano observa signos de violencia, desnutrición, encadenamiento constante o abandono, debe reportarlo a las autoridades competentes. El silencio solo perpetúa el sufrimiento.\n\nOtro aspecto importante es aprender a reconocer y denunciar casos de maltrato. Si un ciudadano observa signos de violencia, desnutrición, encadenamiento constante o abandono, debe reportarlo a las autoridades competentes. El silencio solo perpetúa el sufrimiento.\n\nLa conciencia sobre el consumo también juega un papel en la prevención. Al elegir productos y espectáculos, es recomendable rechazar aquellos que impliquen explotación o crueldad hacia los animales, como circos con fauna silvestre, peleas o crías ilegales.\n\nPrevenir el maltrato animal no es solo una cuestión ética, sino también un reflejo de la calidad humana de una sociedad. Tratar con dignidad a los animales promueve valores de respeto, solidaridad y justicia que se extienden a todas las relaciones sociales.\n\nEn definitiva, la prevención del maltrato animal requiere educación, responsabilidad, leyes firmes y compromiso ciudadano. Cuidar de los animales no es un acto aislado, sino un deber compartido que contribuye a una convivencia más humana, justa y compasiva.");
				break;
			
			case 0: // Volver al Menu Principal
				System.out.println("Volviendo al menu principal...");
				salir = true;
				break;
		
			default:
				System.out.println("\nERROR: Esa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.");
				break;
			}
		}
		
	}
	
}