package app;

import java.util.ArrayList;
import java.util.Scanner;

import model.Comida;
import model.Donacion;
import model.Gato;
import model.Huron;
import model.Perro;
import model.RecursoEducativo;
import model.SolicitudAdopcion;
import model.SolicitudVoluntario;
import model.Usuario;
import util.GestionAdopcion;
import util.GestionAnimal;
import util.GestionDonacion;
import util.GestionRecursoEducativo;
import util.GestionUsuario;
import util.GestionVoluntario;

public class App {

	public static void main(String[] args) {
		// Instancias
		Scanner sc = new Scanner(System.in);
		GestionUsuario gusuario = new GestionUsuario();
		GestionAnimal ganimal = new GestionAnimal();
		GestionAdopcion gadopcion = new GestionAdopcion();
		GestionVoluntario gvoluntario = new GestionVoluntario();
		GestionDonacion gdonacion = new GestionDonacion();
		GestionRecursoEducativo gre = new GestionRecursoEducativo();
		
		// Creamos el ususario "admin" para establezer un usuario admin por defecto
		Usuario usuarioAdmin = new Usuario("admin", "admin");
		usuarioAdmin.setAdmin(true);
		gusuario.addUsuario(usuarioAdmin);
		
		// Variables
		int opcion;
		Usuario usuario = null;
		
		// Programa
		opcion = -1;
		do {
			// Mostrar el usuario y menu
			mostrarMenu(usuario);
			
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			switch (opcion) {
			case 1:
				if (usuario != null) {
					// Si el usuario ha iniciado sesion
					usuario = cerrarSesion();
				} else {
					// Si el usuario no ha iniciado sesion
					usuario = crearCuenta(gusuario);
				}
				break;
				
			case 2:
				if (usuario != null) {
					// Si el usuario ha iniciado sesion
					usuario = configurarCuenta(gusuario, usuario);
				} else {
					// Si el usuario no ha iniciado sesion
					usuario = iniciarSesion(gusuario);
				}
				break;
				
			case 3: menuCatalogo(ganimal);
				break;
				
			case 4: nuevaAdopcion(gadopcion);
				break;
				
			case 5: nuevoVoluntario(gvoluntario);
				break;
				
			case 6: nuevaDonacion(gdonacion);
				break;
				
			case 7: menuRE(gre);
				break;
				
			case 8:
				if (usuario != null && usuario.isAdmin()) {
					// Si el usuario ha iniciado sesion y es admin
					menuAdmin(gusuario);
				} else {
					// Si el usuario no ha iniciado sesion y no es admin
					System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
				}
				break;
				
			case -1: break;	// Este case se usa para que el switch no haga nada cuando reciba -1 
			
			case 0: System.out.println("\nCerrando el programa..."); break;
			
			default: System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
				break;
			}
		} while (opcion != 0);
		// Fin de programa
		
		sc.close();
	}

	private static void menuRE(GestionRecursoEducativo gre) {
		Scanner sc = new Scanner(System.in);
		
		// Datos de ejemplo
		gre.addRecursoEducativo(new RecursoEducativo("Cuidado Responsable de Mascotas", "Tener una mascota es una gran responsabilidad que requiere compromiso, dedicación y cariño. No basta con darle comida y un lugar para dormir; es fundamental cuidar su salud física y emocional para que tenga una vida plena y feliz.\n\nUna alimentación adecuada y equilibrada es básica para mantener a la mascota sana. Además, debe contar siempre con agua limpia y fresca, especialmente en días calurosos. La dieta debe ajustarse según la edad, tamaño y necesidades específicas de cada animal.\n\nEl seguimiento veterinario es indispensable. Vacunas, desparasitaciones y chequeos periódicos previenen enfermedades y detectan problemas a tiempo. También es importante considerar la esterilización para evitar camadas no deseadas y promover la salud del animal.\n\nEl ejercicio diario y la estimulación mental son esenciales para su bienestar. Paseos, juegos y actividades adecuadas a su especie evitan el estrés y comportamientos destructivos, fortaleciendo además el vínculo con su dueño.\n\nLa higiene regular, que incluye baños, corte de uñas y limpieza de sus espacios, ayuda a prevenir enfermedades y mantiene al animal cómodo. Cuidar su entorno también es parte del respeto y la responsabilidad.\n\nLas mascotas necesitan atención emocional y respeto. Debemos aprender a interpretar sus señales para evitar ansiedad o miedo, y nunca recurrir a castigos físicos, que solo dañan la confianza y el bienestar del animal.\n\nLa educación y la paciencia son claves para enseñar normas de convivencia, evitando problemas y facilitando una relación armoniosa. La identificación, como un collar o microchip, es vital para su seguridad en caso de pérdida.\n\nAntes de adoptar, es fundamental evaluar si se puede asumir el compromiso a largo plazo, ya que una mascota depende completamente de sus dueños durante toda su vida. Abandonar nunca es una opción responsable.\n\nEn definitiva, el cuidado responsable implica amor, respeto y dedicación para asegurar que las mascotas tengan una vida digna y feliz, y así construir juntos una sociedad más compasiva."));
		gre.addRecursoEducativo(new RecursoEducativo("La Esterilizacion", "La esterilización de mascotas es un procedimiento veterinario que consiste en la intervención quirúrgica para evitar la reproducción de los animales. En el caso de las hembras se realiza mediante la ovariohisterectomía (extirpación de ovarios y útero), mientras que en los machos se practica la orquiectomía (extirpación de testículos).\n\nUno de los principales beneficios de la esterilización es la reducción de la sobrepoblación animal. Cada año, millones de perros y gatos terminan en refugios o en la calle debido a la falta de hogares responsables. Evitar camadas no deseadas contribuye a disminuir este problema social y de bienestar animal.\n\nAdemás de controlar la natalidad, la esterilización previene diversas enfermedades. En las hembras reduce significativamente el riesgo de tumores mamarios y elimina la posibilidad de infecciones uterinas graves como la piómetra. En los machos, disminuye la incidencia de cáncer testicular y problemas de próstata.\n\nEl procedimiento también tiene un impacto positivo en el comportamiento. En muchos casos, los animales esterilizados son menos propensos a la agresividad, a las fugas en busca de pareja y al marcaje con orina, lo que facilita la convivencia dentro del hogar.\n\nEs importante destacar que la cirugía no cambia la personalidad de la mascota, solo ayuda a estabilizar ciertos comportamientos asociados al instinto reproductivo. El cariño, la energía y el vínculo con sus dueños permanecen intactos.\n\nExisten mitos comunes que desmotivan a algunas personas a optar por la esterilización. Por ejemplo, no es cierto que los animales necesiten tener al menos una camada para estar sanos, ni que inevitablemente engorden después de la cirugía. Con una dieta equilibrada y ejercicio, pueden mantenerse en óptima condición física.\n\nEl momento ideal para esterilizar depende de la especie, raza y estado de salud del animal, pero los veterinarios suelen recomendarlo a una edad temprana, antes del primer celo en hembras y alrededor de los 6 a 8 meses en machos.\n\nEl procedimiento, aunque es una cirugía mayor, se considera seguro cuando lo realiza un profesional veterinario en un entorno adecuado. La recuperación suele ser rápida, con unos pocos días de reposo y cuidados básicos postoperatorios.\n\nEsterilizar a una mascota es un acto de responsabilidad y amor. No solo se protege la salud del animal, sino que también se contribuye a una sociedad más compasiva, con menos abandono y sufrimiento.\n\nEn conclusión, la esterilización es una herramienta fundamental para garantizar el bienestar de los animales de compañía y para fomentar una tenencia responsable. Informarse y tomar la decisión consciente de esterilizar es una de las mejores formas de cuidar a nuestras mascotas."));
		gre.addRecursoEducativo(new RecursoEducativo("Prevencion del Maltrato Animal", "La prevención del maltrato animal es un tema esencial para garantizar el bienestar de todas las especies que conviven con los seres humanos. Se entiende como maltrato no solo la violencia física, sino también el abandono, la negligencia en cuidados básicos, la explotación y cualquier acción que cause sufrimiento innecesario a los animales.\n\nUno de los primeros pasos para prevenirlo es la educación y concienciación. Desde temprana edad, es importante enseñar a niños y jóvenes el valor del respeto hacia los animales, fomentando la empatía y la responsabilidad. Una sociedad consciente es menos propensa a tolerar el maltrato.\n\nLa tenencia responsable de mascotas es otra medida clave. Esto implica brindar alimento adecuado, atención veterinaria, espacio apropiado, compañía y, en general, satisfacer las necesidades físicas y emocionales del animal. Una mascota no es un objeto ni un entretenimiento pasajero, sino un ser vivo dependiente de nuestros cuidados.\n\nAsimismo, la esterilización contribuye indirectamente a prevenir el maltrato, ya que ayuda a controlar la sobrepoblación. Muchos animales terminan abandonados en las calles o en refugios porque nacen más crías de las que pueden ser adoptadas, y esta situación los expone al hambre, las enfermedades y la violencia.\n\nLas leyes y normativas de protección animal cumplen un papel fundamental. Contar con marcos legales claros que sancionen el maltrato y el abandono envía un mensaje contundente a la sociedad. Además, es necesario que estas leyes se acompañen de vigilancia, denuncias y aplicación efectiva de sanciones.\n\nLa colaboración con organizaciones de protección animal también es una forma de prevenir el maltrato. Estas entidades rescatan, rehabilitan y promueven la adopción responsable, además de realizar campañas educativas. Apoyarlas con voluntariado o donaciones fortalece su capacidad de acción.\n\nOtro aspecto importante es aprender a reconocer y denunciar casos de maltrato. Si un ciudadano observa signos de violencia, desnutrición, encadenamiento constante o abandono, debe reportarlo a las autoridades competentes. El silencio solo perpetúa el sufrimiento.\n\nOtro aspecto importante es aprender a reconocer y denunciar casos de maltrato. Si un ciudadano observa signos de violencia, desnutrición, encadenamiento constante o abandono, debe reportarlo a las autoridades competentes. El silencio solo perpetúa el sufrimiento.\n\nLa conciencia sobre el consumo también juega un papel en la prevención. Al elegir productos y espectáculos, es recomendable rechazar aquellos que impliquen explotación o crueldad hacia los animales, como circos con fauna silvestre, peleas o crías ilegales.\n\nPrevenir el maltrato animal no es solo una cuestión ética, sino también un reflejo de la calidad humana de una sociedad. Tratar con dignidad a los animales promueve valores de respeto, solidaridad y justicia que se extienden a todas las relaciones sociales.\n\nEn definitiva, la prevención del maltrato animal requiere educación, responsabilidad, leyes firmes y compromiso ciudadano. Cuidar de los animales no es un acto aislado, sino un deber compartido que contribuye a una convivencia más humana, justa y compasiva."));
		
		int opcion = -1;
		do {
			System.out.println("\n--------[Recursos Educativos]--------");
			for (int i=0; i<gre.getRecursosEducativos().size(); i++) {
				System.out.println((i+1) + " : " + gre.getRecursosEducativos().get(i).getNombre());
			}
			System.out.println("0 : Salir");
			
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			if(opcion >= 1 && opcion <= (gre.getRecursosEducativos().size() +1)) {
				RecursoEducativo r = gre.getRecursosEducativos().get(opcion-1);
				System.out.println("\n[" + r.getNombre() + "]\n\n" + r.getContenido());
			} else if (opcion != 0){
				System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
			}
		} while (opcion != 0);
	}

	private static void nuevaDonacion(GestionDonacion gdonacion) {
		Scanner sc = new Scanner(System.in);
		
		double valor = 0;
		String nombre = null;
		String mensaje = null;
		String metodoPago = null;
		
		System.out.println("\n--------[ ENVIAR UNA DONACION ]--------");
		do {
			System.out.print("\nCantidad de donacion: "); 
			valor = sc.nextInt();
			sc.nextLine();
			
			if (valor < 0) {
				System.out.println("[ERROR]\tEl valor debe ser mayor que 0.");
			}		
		} while (valor <= 0);
        
		System.out.print("\nNombre de donador: ");
		nombre = sc.nextLine();
		
		System.out.print("\nMensaje: ");
		mensaje = sc.nextLine();
		
		int opcion = 0;
		do {
			System.out.print("\nMétodos de pago:"
					+ "\n1. Tarjeta"
					+ "\n2. PayPal"
					+ "\n3. Transferencia");
			
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			switch (opcion) {
			case 1: metodoPago = "Targeta";
				break;
			case 2: metodoPago = "PayPal";
				break;
			case 3: metodoPago = "Transferencia";
				break;
			case -1: break;
			default:
				System.out.println("[ERROR]\tEsa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.\n");
				break;
			}
		} while (opcion < 1 || opcion > 3);
		
        gdonacion.addDonacion(new Donacion(valor, nombre, mensaje, metodoPago));
        System.out.println("\n¡Muchas gracias por su donación!");
	}

	private static void nuevoVoluntario(GestionVoluntario gvoluntario) {
		Scanner sc = new Scanner(System.in);
		
		// Datos a guardar
		String nombre = null;
		String apellido = null;
		String email = null;
		int telefono = 0;
		String actividad = null;
		String disponibilidad = null;
		String razon = null;
		
		// Recogemos las respuestas del usuario
		System.out.println("\n--------[FORMULARIO DE SERVICIO DE VOLUNTARIADO]--------");
		System.out.print("\nNombre: ");
		nombre = sc.nextLine();

        System.out.print("\nApellido: ");
        apellido = sc.nextLine();

	    System.out.print("\nCorreo electronico: ");
	    email = sc.nextLine();
        
        System.out.print("\nNumero de telefono: ");
        telefono = sc.nextInt();
        sc.nextLine();
        
        for (boolean salir=false; salir==false;) {
        	System.out.print("\n¿En qué actividad te gustaría participar?"
        			+ "\n1. Paseadores"
        			+ "\n2. Cuidadores en Refugios"
        			+ "\n3. Entrenadores de perros"
        			+ "\n4. Voluntarios de Rescate"
        			+ "\n5. Voluntarios de difusión y adopción");
        	
			// Recogemos la opcion del usuario
        	int opcion = -1;
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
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
			case -1: break;
			default:
				System.out.println("[ERROR]\tEsa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.\n");
				break;
			}
        }
        
        for (boolean salir=false; salir==false;) {
        	System.out.print("\n¿Cuando puedes participar?"
        			+ "\n1. Fines de semana"
        			+ "\n2. Entre semana");
        	
			int opcion = -1;
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			switch (opcion) {
			case 1:
				disponibilidad = "Fines de semana";
				salir = true;
				break;
			case 2:
				disponibilidad = "Entre semana";
				salir = true;
				break;
			case -1: break;
			default:
				System.out.println("[ERROR]\tEsa opcion no existe, por favor intetnte de nuevo introduciendo un valor numerico.\n");
				break;
			}
        }
        
        System.out.println("\n¿Por qué deseas ser Voluntario?");
        razon = sc.nextLine();
        
        gvoluntario.addSolicitudVoluntario(new SolicitudVoluntario(nombre, apellido, email, telefono, actividad, disponibilidad, razon));
        System.out.println("\nSus respuestas han sido guardadas.");
		
	}

	private static void nuevaAdopcion(GestionAdopcion gadopcion) {
		Scanner sc = new Scanner(System.in);
		
		// Datos a guardar
		String nombre = null;
		String apellido = null;
		String direccion = null;
		String email = null;
		int telefono = 0;
		String nombreAnimal = null;
		String razon = null;
		
		// Recogemos las respuestas del usuario
		System.out.println("\n--------[SOLICITUD DE ADOPCIÓN]--------");
        System.out.print("\nNombre: ");
        nombre = sc.nextLine();
        
        System.out.print("\nApellido: ");
        apellido = sc.nextLine();
        
        System.out.print("\nDirección: ");
        direccion = sc.nextLine();
        
        System.out.print("\nCorreo electronico: ");
        email = sc.nextLine();

        System.out.print("\nTelefono: ");
        telefono = sc.nextInt();
        sc.nextLine();
        
        System.out.print("\nNombre del animal que deseas adoptar: ");
        nombreAnimal = sc.nextLine();

        System.out.print("¿\nPor qué deseas adoptar a este animal en especial?: ");
        razon = sc.nextLine();
        
        gadopcion.addAdopcion(new SolicitudAdopcion(nombre, apellido, email, telefono, direccion, nombreAnimal, razon));
        System.out.println("\nSus respuestas han sido guardadas.");
	}

	private static void menuCatalogo(GestionAnimal ganimal) {
		Scanner sc = new Scanner(System.in);
		
		// Datos de ejemplo
		ArrayList<Comida> comidas = new ArrayList<Comida>();
		ArrayList<String> caracteristicas = new ArrayList<String>();
		ArrayList<String> necesidadesEspeciales = new ArrayList<String>();
		ganimal.addPerro(new Perro("Miguel", 5, comidas, caracteristicas, necesidadesEspeciales, "raza placeholder"));
		ganimal.addGato(new Gato("Michi", 3, comidas, caracteristicas, necesidadesEspeciales, "raza placeholder"));
		ganimal.addHuron(new Huron("Michi", 2, comidas, caracteristicas, necesidadesEspeciales, "raza placeholder"));
		ganimal.addPerro(new Perro("Miguel", 5, comidas, caracteristicas, necesidadesEspeciales, "raza placeholder"));
		ganimal.addGato(new Gato("Michi", 3, comidas, caracteristicas, necesidadesEspeciales, "raza placeholder"));
		ganimal.addHuron(new Huron("Michi", 2, comidas, caracteristicas, necesidadesEspeciales, "raza placeholder"));
		
		// Catalogo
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
				System.out.println("--------[ CATALOGO DE PERROS]--------\n");
				
				for(int i=0; i<ganimal.getPerros().size(); i++) {
					Perro p = ganimal.getPerros().get(i);
					System.out.println(" - " + p.getNombre() + " " + p.getRaza() + " de " + p.getEdad() + " años");
				}
				break;
				
			case 2:
				System.out.println("--------[ CATALOGO DE GATOS]--------\n");
				
				for(int i=0; i<ganimal.getGatos().size(); i++) {
					Gato g = ganimal.getGatos().get(i);
					System.out.println(" - " + g.getNombre() + " " + g.getRaza() + " de " + g.getEdad() + " años");
				}
				break;
			case 3:
				System.out.println("--------[ CATALOGO DE HURÓNES]--------\n");
				
				for(int i=0; i<ganimal.getHurones().size(); i++) {
					Huron h = ganimal.getHurones().get(i);
					System.out.println(" - " + h.getNombre() + " " + h.getRaza() + " de " + h.getEdad() + " años");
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

	private static void menuAdmin(GestionUsuario gusuario) {
		Scanner sc = new Scanner(System.in);
		
		int opcion = -1;
		do {
			System.out.println("\n--------[ MENU ADMIN ]--------\n" +
					"1 : Mostrar los usuarios\n" +
					"2 : Mostrar el historial de usuarios\n" +
					"3 : Eliminar usuarios\n" +
					"4 : Modificar usuarios\n" +
					"5 : Agregar administradores\n" +
					"6 : Quitar administradores\n" +
					"0 : Salir");
			
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			switch (opcion) {
			case 1:
				System.out.println("\n--------[ USUARIOS ]--------\n"
						+ "[ID]\t[Nombre]");
				for (int i=0; i<gusuario.getUsuarios().size(); i++) {
					Usuario u = gusuario.getUsuarios().get(i);
					System.out.println(" " + u.getInstancia() + "\t " + u.getNombre());
				}
				break;
				
			case 2:
				System.out.println("\n--------[ HISTORIAL DE USUARIOS ]--------\n"
						+ "[ID]\t[Nombre]");
				for (int i=0; i<gusuario.getHistorialUsuarios().size(); i++) {
					Usuario u = gusuario.getHistorialUsuarios().get(i);
					System.out.println(" " + u.getInstancia() + "\t " + u.getNombre());
				}
				break;
				
			case 3:
				// Recogemos el nombre del usuario que se desea eliminar
				System.out.print("Nombre de usuario a eliminar: ");
				String nombreElim = sc.nextLine().trim();
				
				// Comprobamos si el usuario existe
				if (gusuario.getUsuarios().contains(new Usuario(nombreElim, null))) {
					for (int i=0; i<gusuario.getUsuarios().size(); i++) {
						Usuario u = gusuario.getUsuarios().get(i);
						if (u.getNombre().equals(nombreElim)) {
							gusuario.removeUsuario(u);
							System.out.println("\nEl usuario \"" + nombreElim + "\" ha sido eliminado.");
						}
					}
				} else {
					// Si el usuario no existe
					System.out.println("\nEl usuario \"" + nombreElim + "\" no existe.");
				}
				break;
				
			case 4: // Aqui llamo al metodo
				// Recogemos el nombre del usuario que se desea modificar
				System.out.print("Nombre de usuario a modificar: ");
				String nombreMod = sc.nextLine().trim();
				
				// Comprobamos si el usuario existe
				if (gusuario.getUsuarios().contains(new Usuario(nombreMod, null))) {
					for (int i=0; i<gusuario.getUsuarios().size(); i++) {
						Usuario u = gusuario.getUsuarios().get(i);
						if (u.getNombre().equals(nombreMod)) {
							System.out.println("\nUsuario encontrado.\n"
									+ "Que propiedad deseas modificar?\n"
									+ "1 : Cambiar nombre\n"
									+ "2 : Cambiar contraseña");
							
							int opcion2 = -1;
							// Recogemos la opcion del usuario
							try {
								System.out.print(">> ");
								opcion2 = sc.nextInt();
							} catch (Exception e) {
								System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
								opcion2 = -1; // Cambiamos opcion a -1 para que el switch no haga nada
							}
							sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
							
							if (opcion2 == 1) {
								System.out.print("Nuevo nombre: ");
								String nuevoNombre = sc.nextLine().trim();
								
								// Comprobamos si ya existe un usario con ese nombre
								boolean nombreExiste = false;
								for (int n=0; n<gusuario.getUsuarios().size(); n++) {
									Usuario u2 = gusuario.getUsuarios().get(n);
									if (u2.getNombre().equals(nuevoNombre)) {
										nombreExiste = true;
									}
								}
								
								if (nombreExiste == false) {
									u.setNombre(nuevoNombre);
									System.out.println("\nSe han realizado los cambios.");
								} else {
									System.out.println("\n[ERROR]\tEl nombre introducido ya esta en uso por otra cuenta.");
								}
							} else if (opcion2 == 2) {
								System.out.print("Nuevo contraseña: ");
								u.setContrasenia(sc.nextLine());
								System.out.println("\nSe han realizado los cambios.");
							} else if (opcion2 != -1){
								System.out.println("\n[ERROR]\tLa opcion \"" + opcion2 + "\" no existe.");
							}
						}
					}
				} else {
					// Si el usuario no existe
					System.out.println("\nEl usuario \"" + nombreMod + "\" no existe.");
				}
				break;
				
			case 5:
				// Recogemos el nombre del usuario que se desea añadir
				System.out.print("Nombre de usuario a añadir: ");
				String nombreAdminAdd = sc.nextLine().trim();
				
				// Comprobamos si el usuario existe
				if (gusuario.getUsuarios().contains(new Usuario(nombreAdminAdd, null))) {
					for (int i=0; i<gusuario.getUsuarios().size(); i++) {
						Usuario u = gusuario.getUsuarios().get(i);
						if (u.getNombre().equals(nombreAdminAdd)) {
							u.setAdmin(true);
							System.out.println("\nSe han concedido permisos de administrador a \"" + nombreAdminAdd + "\".");
						}
					}
				} else {
					// Si el usuario no existe
					System.out.println("\nEl usuario \"" + nombreAdminAdd + "\" no existe.");
				}
				break;
				
			case 6:
				// Recogemos el nombre del administrador que se desea quitar
				System.out.print("Nombre de administrador a quitar: ");
				String nombreAdminRem = sc.nextLine().trim();
				
				// Comprobamos si el usuario existe
				if (gusuario.getUsuarios().contains(new Usuario(nombreAdminRem, null))) {
					for (int i=0; i<gusuario.getUsuarios().size(); i++) {
						Usuario u = gusuario.getUsuarios().get(i);
						if (u.getNombre().equals(nombreAdminRem)) {
							u.setAdmin(false);
							System.out.println("\nSe han quitado los permisos de administrador de \"" + nombreAdminRem + "\".");
						}
					}
				} else {
					// Si el usuario no existe
					System.out.println("\nEl usuario \"" + nombreAdminRem + "\" no existe.");
				}
				break;
				
			case -1: break;	// Este case se usa para que el switch no haga nada cuando reciba -1 
			
			case 0: break;
			
			default: System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
				break;
			}
			
		} while (opcion != 0);
	}

	private static Usuario configurarCuenta(GestionUsuario gusuario, Usuario usuario) {
		Scanner sc = new Scanner(System.in);
		
		int opcion = -1;
		do {
			System.out.println("\n--------[ CONFIGURACION DE CUENTA ]--------\n" +
					"1 : Cambiar nombre de usuario\n" +
					"2 : Cambiar contraseña\n" +
					"3 : Eliminar cuenta\n" +
					"0 : Salir");
			
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			switch (opcion) {
			case 1:
				// Recogemos el nuevo nombre de usuario
				System.out.print("Nuevo nombre de usuario: ");
				String nombreNuevo = sc.nextLine();
				
				// Comprobamos si ya existe un usario con ese nombre
				boolean nombreExiste = false;
				for (int n=0; n<gusuario.getUsuarios().size(); n++) {
					Usuario u2 = gusuario.getUsuarios().get(n);
					if (u2.getNombre().equals(nombreNuevo)) {
						nombreExiste = true;
					}
				}
				
				if (nombreExiste == false) {
					usuario.setNombre(nombreNuevo);
					System.out.println("\nSe han realizado los cambios.");
				} else {
					System.out.println("\n[ERROR]\tEl nombre introducido ya esta en uso por otra cuenta.");
				}
				break;
				
			case 2:
				System.out.print("Nuevo contraseña: ");
				usuario.setContrasenia(sc.nextLine());
				System.out.println("\nSe han realizado los cambios.");
				break;
				
			case 3:
				System.out.println("Estas seguro que quieres eliminar esta cuenta?");
				String confirmacion = sc.nextLine().trim().toLowerCase();
				
				// Le pedimos una confirmacion al usuario
				if(confirmacion.equals("si")) {
					System.out.println("Eliminando cuenta...");
					gusuario.removeUsuario(usuario);
					return null;
				} else {
					System.out.println("Operacion cancelada.");
				}
				
				break;
				
			case -1: break;	// Este case se usa para que el switch no haga nada cuando reciba -1 
			
			case 0: break;
			
			default: System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
				break;
			}
			
		} while (opcion != 0);
		return usuario;
	}
	
	private static Usuario iniciarSesion(GestionUsuario gusuario) {
		Scanner sc = new Scanner(System.in);
		
		// Recogemos el nombre de usuario
		System.out.print("Nombre: ");
		String nombre = sc.nextLine().trim();
		
		if (gusuario.getUsuarios().contains(new Usuario(nombre, null))) {
			// Si el usuario existe
			for (int i=0; i<gusuario.getUsuarios().size(); i++) {
				Usuario u = gusuario.getUsuarios().get(i);
				if (u.getNombre().equals(nombre)) {
					// Recogemos la contraseña
					System.out.print("Contraseña: ");
					String contrasenia = sc.nextLine().trim();
					if (u.getContrasenia().equals(contrasenia)) {
						// Si la contraseña es correcta
						System.out.println("\nIniciando sesion como \"" + nombre + "\".");
						return u;
					} else {
						// Si la contraseña es incorrecta
						System.out.println("\n[ERROR]\tLa contraseña es incorrecta");
					}
				}
			}
		} else {
			// Si el usuario no existe
			System.out.println("\nEl usuario \"" + nombre + "\" no existe.");
		}
		return null;
	}

	private static Usuario crearCuenta(GestionUsuario gusuario) {
		Scanner sc = new Scanner(System.in);
		
		// Recogemos el nombre de usuario
		System.out.print("Nombre: ");
		String nombre = sc.nextLine().trim();
		if (!gusuario.getUsuarios().contains(new Usuario(nombre, null))) {
			// Si no existe un usuario con el nombre introducido
			
			// Recogemos la contraseña
			System.out.print("Contraseña: ");
			String contrasenia = sc.nextLine().trim();
			
			// Instanciamos, añadimos el nuevo usuario y devolvemos el nuevo usuario
			Usuario nuevoUsuario = new Usuario(nombre, contrasenia);
			gusuario.addUsuario(nuevoUsuario);
			System.out.println("\nEl usuario \"" + nombre + "\" ha sido creado");
			return nuevoUsuario;
		} else {
			// Si ya existe un usuario con el nombre introducido
			System.out.println("\n[ERROR]\tYa existe una cuenta con el nombre \"" + nombre + "\".");
		}
		return null;
	}

	private static Usuario cerrarSesion() {
		System.out.println("\nCerrando sesion...");
		return null;
	}

	private static void mostrarMenu(Usuario usuario) {
		if (usuario == null) {
			// Si no ha iniciado sesion
			System.out.println("\n--------[ MENU ]--------\n" +
					"1 : Crear una nueva cuenta\n" +
					"2 : Iniciar sesion\n" +
					"3 : Catalogo de animales\n" +
					"4 : Adoptar a un animal\n" +
					"5 : Servicio de voluntariado\n" +
					"6 : Hacer una donacion\n" +
					"7 : Recursos Educativos\n" +
					"0 : Salir");		
		} else if (usuario.isAdmin()) {
			// Si ha iniciado sesion y es admin
			System.out.println("\nUsuario: " + usuario.getNombre() + " (admin)");
			System.out.println("--------[ MENU ]--------\n" +
					"1 : Cerrar sesion\n" +
					"2 : Configurar cuenta\n" +
					"3 : Catalogo de animales\n" +
					"4 : Adoptar a un animal\n" +
					"5 : Servicio de voluntariado\n" +
					"6 : Hacer una donacion\n" +
					"7 : Recursos Educativos\n" +
					"8 : Menu Admin\n" +
					"0 : Salir");
		} else {
			// Si ha iniciado sesion
			System.out.println("\nUsuario: " + usuario.getNombre());
			System.out.println("--------[ MENU ]--------\n" +
					"1 : Cerrar sesion\n" +
					"2 : Configurar cuenta\n" +
					"3 : Catalogo de animales\n" +
					"4 : Adoptar a un animal\n" +
					"5 : Servicio de voluntariado\n" +
					"6 : Hacer una donacion\n" +
					"7 : Recursos Educativos\n" +
					"0 : Salir");
		}
	}

}
