package view;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Actividad;
import model.Animal;
import model.Gato;
import model.Huron;
import model.Perro;
import model.RecursoEducativo;
import model.Usuario;
import util.GestionActividad;
import util.GestionAdopcion;
import util.GestionAnimal;
import util.GestionDonacion;
import util.GestionPersona;
import util.GestionRecursoEducativo;
import util.GestionUsuario;
import util.GestionVoluntario;
import util.RegistroLog;

public class VistaMain {

	// Instanciamos Scanner y las clases de gestion
	private static Scanner sc = new Scanner(System.in);
	private static GestionUsuario gusuario = new GestionUsuario();
	private static GestionAnimal ganimal = new GestionAnimal();
	private static GestionAdopcion gadopcion = new GestionAdopcion();
	private static GestionActividad gactividad = new GestionActividad();
	private static GestionVoluntario gvoluntario = new GestionVoluntario();
	private static GestionDonacion gdonacion = new GestionDonacion();
	private static GestionRecursoEducativo gre = new GestionRecursoEducativo();
	private static GestionPersona gpersona = new GestionPersona();
	
	
	private static Usuario usuario = null;
	
	// Metodo del menu principal
	public static void menu() throws SQLException, IOException {
		// Variables
		int opcion;
		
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
					cerrarSesion();
				} else {
					// Si el usuario no ha iniciado sesion
					crearCuenta();
				}
				break;
				
			case 2:
				if (usuario != null) {
					// Si el usuario ha iniciado sesion
					configurarCuenta();
				} else {
					// Si el usuario no ha iniciado sesion
					iniciarSesion();
				}
				break;
				
			case 3: menuCatalogo();
				break;
				
			case 4: nuevaAdopcion();
				break;
				
			case 5: nuevoVoluntario();
				break;
				
			case 6: nuevaDonacion();
				break;
				
			case 7: menuRE();
				break;
				
			case 8:
				if (usuario != null && usuario.isAdmin()) {
					// Si el usuario ha iniciado sesion y es admin
					menuAdmin();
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

	private static void menuRE() throws SQLException, IOException {
		ArrayList<RecursoEducativo> listaRE = gre.consultarRecursos();
		
		int opcion = -1;
		do {
			System.out.println("\n--------[Recursos Educativos]--------");
			for (int i=0; i<listaRE.size(); i++) {
				System.out.println((i+1) + " : " + listaRE.get(i).getNombre());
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
			
			if(opcion >= 1 && opcion <= (listaRE.size())) {
				RecursoEducativo r = listaRE.get(opcion-1);
				System.out.println("\n[" + r.getNombre() + "]\n\n" + r.getContenido());
			} else if (opcion != 0){
				System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
			}
		} while (opcion != 0);
	}

	private static void nuevaDonacion() throws SQLException, IOException {
		
		double valor = 0;	// EUR
		String nombre = null;
		String mensaje = null;
		String metodoPago = null;
		
		System.out.println("\n--------[ ENVIAR UNA DONACION ]--------");
		do {
			System.out.print("\nCantidad de donacion: "); 
			valor = sc.nextDouble();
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
			System.out.println("\nSeleccione un método de pago:"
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
		
        if (gdonacion.enviarDonacion(valor, nombre, mensaje, metodoPago)) {
        	System.out.println("\n¡Muchas gracias por su donación!");
        } else {
        	System.out.println("\n[ERROR]\tNo se podido completar la donación.");
        }
	}

	private static void nuevoVoluntario() throws IOException, SQLException {
		
		// Datos a guardar
		String nombre = null;
		String apellidos = null;
		String email = null;
		int telefono = 0;
		Actividad actividad = null;
		String dNI = null;
		
		// Recogemos las respuestas del usuario
		System.out.println("\n--------[FORMULARIO DE SERVICIO DE VOLUNTARIADO]--------");
		
		ArrayList<Actividad> listaActividades = gactividad.consultarActividadesDisponibles();
		
		int opcion = -1;
		do {
			System.out.println("\nSeleccione una de las siguientes actividades en la que quieres participar:");
			for (int i=0; i<listaActividades.size(); i++) {
				System.out.println((i+1) + " : " + listaActividades.get(i).getNombre());
			}
			
			// Recogemos la opcion del usuario
			try {
				System.out.print(">> ");
				opcion = sc.nextInt();
			} catch (Exception e) {
				System.out.println("\n[ERROR]\tEl menu debe recibir un numero entero.");
				opcion = -1; // Cambiamos opcion a -1 para que el switch no haga nada
			}
			sc.nextLine();	// Hacemos un nextLine() para limpiar el buffer
			
			if(opcion >= 1 && opcion <= (listaActividades.size())) {
				actividad = listaActividades.get(opcion-1);
			} else {
				System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
			}
		} while (opcion < 1 || opcion > listaActividades.size());
		
        System.out.print("\nDNI: ");
        dNI = sc.nextLine().toUpperCase();
        
        // Si no existe la persona, guardamos los datos de esta nueva persona
        if (!gpersona.existePersona(dNI)) {
        	System.out.print("\nNombre: ");
        	nombre = sc.nextLine();
        	
        	System.out.print("\nApellidos: ");
        	apellidos = sc.nextLine();
        	
        	System.out.print("\nCorreo electronico: ");
        	email = sc.nextLine();
        	
        	System.out.print("\nTelefono: ");
        	telefono = sc.nextInt();
        	sc.nextLine();
        	
        	gpersona.addPersona(dNI, nombre, apellidos, telefono, email);
        }

        if (!gvoluntario.existeSolicitud(dNI, actividad.getId())) {
        	if (gvoluntario.enviarSolicitud(dNI, actividad.getId())) {
        		System.out.println("\nSus respuestas han sido guardadas.");
        	} else {
        		System.out.println("\n[ERROR]\tNo se ha podido enciar la solicitud.");
        	}   	
        } else {
    		System.out.println("\n[ERROR]\tHa occurrido un problema con la solicitud.");
    	}  
	}

	private static void nuevaAdopcion() throws SQLException, IOException {
		
		// Datos a guardar
		String nombre = null;
		String apellidos = null;
		String dNI = null;
		String email = null;
		int telefono = 0;
		String nombreAnimal = null;
		
		// Recogemos las respuestas del usuario
		System.out.println("\n--------[SOLICITUD DE ADOPCIÓN]--------");
        System.out.print("\nDNI: ");
        dNI = sc.nextLine().toUpperCase();
        
        if (!gpersona.existePersona(dNI)) {
        	System.out.print("\nNombre: ");
        	nombre = sc.nextLine();
        	
        	System.out.print("\nApellidos: ");
        	apellidos = sc.nextLine();
        	
        	System.out.print("\nCorreo electronico: ");
        	email = sc.nextLine();
        	
        	System.out.print("\nTelefono: ");
        	telefono = sc.nextInt();
        	sc.nextLine();
        	
        	gpersona.addPersona(dNI, nombre, apellidos, telefono, email);
        	gpersona.addCliente(dNI);
        } else {
        	if (!gpersona.existeCliente(dNI)) {
        		gpersona.addCliente(dNI);
        	}
        }
		
        System.out.print("\nIntroduce el nombre del animal que deseas adoptar: ");
        nombreAnimal = sc.nextLine().trim();
        
        if(ganimal.existeAnimal(nombreAnimal)) {
        	Animal a = ganimal.getAnimal(nombreAnimal);
        	if (!gadopcion.existeSolicitud(dNI, a.getId())) {
        		if (gadopcion.crearSolicitud(dNI, a.getId())) {
        			System.out.println("\nGracias por su solicitud!");
        		} else {
        			System.out.println("\n[ERROR]\tNo se ha podido completar la solicitud.");
        		}
        	} else {
        		System.out.println("\n[ERROR]\tYa se ha hecho esta solicitud.");
        	}
        } else {
        	System.out.println("\nNo se ha encontrado un animal con el nombre \"" + nombreAnimal + "\".");
        }
        
	}

	private static void menuCatalogo() throws SQLException, IOException {
		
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
				ArrayList<Animal> listaPerros = ganimal.selectPerros();
				if (!listaPerros.isEmpty()) {
					System.out.println("\n--------[ CATALOGO DE PERROS]--------\n");
					for (int i=0; i<listaPerros.size(); i++) {
						Perro p = (Perro) listaPerros.get(i);
						if(p.isDisp()) {
							System.out.println("\n - Nombre: " + p.getNombre());
						} else {
							System.out.println("\n - Nombre: " + p.getNombre() + " (No disponible)");
						}
						System.out.println("   Edad: " + p.getEdad());
						System.out.println("   Caracteristicas:");
						for(int n=0; n<p.getCaracteristicas().size(); n++) {
							System.out.println("    " + (n+1) + ". " + p.getCaracteristicas().get(n));
						}
						System.out.println("   Necesidades especiales:");
						for(int n=0; n<p.getNecesidadesEspeciales().size(); n++) {
							System.out.println("    " + (n+1) + ". " + p.getNecesidadesEspeciales().get(n));
						}
						System.out.println("   Peso: " + p.getPeso());
					}
				} else {
					System.out.println("\nEl catalogo de perros esta vacio.");
				}
				
				break;
				
			case 2:
				ArrayList<Animal> listaGatos = ganimal.selectGatos();
				if (!listaGatos.isEmpty()) {
					System.out.println("--------[ CATALOGO DE GATOS]--------\n");
					for (int i=0; i<listaGatos.size(); i++) {
						Gato g = (Gato) listaGatos.get(i);
						if(g.isDisp()) {
							System.out.println("\n - Nombre: " + g.getNombre());
						} else {
							System.out.println("\n - Nombre: " + g.getNombre() + " (No disponible)");
						}
						System.out.println("   Edad: " + g.getEdad());
						System.out.println("   Caracteristicas:");
						for(int n=0; n<g.getCaracteristicas().size(); n++) {
							System.out.println("    " + (n+1) + ". " + g.getCaracteristicas().get(n));
						}
						System.out.println("   Necesidades especiales:");
						for(int n=0; n<g.getNecesidadesEspeciales().size(); n++) {
							System.out.println("    " + (n+1) + ". " + g.getNecesidadesEspeciales().get(n));
						}
						System.out.println("   Peso: " + g.getPeso());
					}
				} else {
					System.out.println("\nEl catalogo de gatos esta vacio.");
				}
				
				break;
			case 3:
				ArrayList<Animal> listaHurones = ganimal.selectHurones();
				if (!listaHurones.isEmpty()) {
					System.out.println("--------[ CATALOGO DE HURÓNES]--------\n");
					for (int i=0; i<listaHurones.size(); i++) {
						Huron h = (Huron) listaHurones.get(i);
						if(h.isDisp()) {
							System.out.println("\n - Nombre: " + h.getNombre());
						} else {
							System.out.println("\n - Nombre: " + h.getNombre() + " (No disponible)");
						}
						System.out.println("   Edad: " + h.getEdad());
						System.out.println("   Caracteristicas:");
						for(int n=0; n<h.getCaracteristicas().size(); n++) {
							System.out.println("    " + (n+1) + ". " + h.getCaracteristicas().get(n));
						}
						System.out.println("   Necesidades especiales:");
						for(int n=0; n<h.getNecesidadesEspeciales().size(); n++) {
							System.out.println("    " + (n+1) + ". " + h.getNecesidadesEspeciales().get(n));
						}
						System.out.println("   Peso: " + h.getPeso());
					}
				} else {
					System.out.println("\nEl catalogo de hurónes esta vacio.");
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

	private static void menuAdmin() throws SQLException, IOException {
		int opcion = -1;
		do {
			System.out.println("\n--------[ MENU ADMIN ]--------\n" +
					"1 : Mostrar los usuarios\n" +
					"2 : Mostrar el historial de usuarios\n" +
					"3 : Eliminar a un usuario\n" +
					"4 : Modificar usuarios\n" +
					"5 : Agregar administradores\n" +
					"6 : Quitar administradores\n" +
					"7 : Consultar los registros de la BBDD\n" +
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
				ArrayList<Usuario> listaUsuarios = gusuario.selectUsuarios();
				if (!listaUsuarios.isEmpty()) {
					System.out.println("\n--------[ USUARIOS ]--------\n"
							+ "[ID]\t[Nombre]");					
					for (int i=0; i<listaUsuarios.size(); i++) {
						Usuario u = listaUsuarios.get(i);
						if (u.isAdmin()) {
							System.out.println(" " + u.getId() + "\t " + u.getNombre() + " (admin)");
						} else {
							System.out.println(" " + u.getId() + "\t " + u.getNombre());
						}
					}
				} else {
					System.out.println("\n[ERROR]\tHa occurrido un error al consultar la lista de usuarios.");
				}
				break;
			
			case 2:
				ArrayList<Usuario> listaHistorialUsuarios = gusuario.selectHistorialUsuarios();
				if (!listaHistorialUsuarios.isEmpty()) {
					System.out.println("\n--------[ HISTORIAL DE USUARIOS ]--------\n"
							+ "[ID]\t[Nombre]");					
					for (int i=0; i<listaHistorialUsuarios.size(); i++) {
						Usuario u = listaHistorialUsuarios.get(i);
						if (u.isAdmin()) {
							System.out.println(" " + u.getId() + "\t " + u.getNombre() + " (eliminado)");
						} else {
							System.out.println(" " + u.getId() + "\t " + u.getNombre());
						}
					}
				} else {
					System.out.println("\n[ERROR]\tHa occurrido un error al consultar la lista de usuarios.");
				}
				break;
				
			case 3:
				// Recogemos el nombre del usuario que se desea eliminar
				System.out.print("Nombre de usuario a eliminar: ");
				String nombreElim = sc.nextLine().trim();
				
				// Comprobamos si el usuario existe
				if (gusuario.existeUsuario(nombreElim)) {
					Usuario u = gusuario.getUsuario(nombreElim);
					System.out.println(u.toString());
					if (u.isAdmin()) {
						System.out.println("\n[ERROR]\tNo se puede eliminar a un usuario con permisos de administrador.");
					} else {
						if (gusuario.removeUsuario(u)) {
							System.out.println("\nEl usuario \"" + nombreElim + "\" ha sido eliminado.");							
						} else {
							System.out.println("\n[ERROR]\tNo se ha podido eliminar al usuario.");
						}
					}
				} else {
					// Si el usuario no existe
					System.out.println("\nEl usuario \"" + nombreElim + "\" no existe.");
				}
				break;
			
			case 4:
				// Recogemos el nombre del usuario que se desea modificar
				System.out.print("Nombre de usuario a modificar: ");
				String nombreMod = sc.nextLine().trim();
				
				// Comprobamos si el usuario existe
				if (gusuario.existeUsuario(nombreMod)) {
					Usuario u = gusuario.getUsuario(nombreMod);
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
						if (!gusuario.existeUsuario(nuevoNombre)) {
							if (gusuario.updateNombre(nuevoNombre, u.getId())) {
								System.out.println("\nSe han realizado los cambios.");
								if(usuario.getId() == u.getId()) {
									usuario.setNombre(nuevoNombre);
								}
							} else {
								System.out.println("\n[ERROR]\tNo se ha podido realizar los cambios.");
							}
						} else {
							System.out.println("\n[ERROR]\tEl nombre introducido ya esta en uso por otro usuario.");
						}
					} else if (opcion2 == 2) {
						System.out.print("Nueva contraseña: ");
						String nuevaContrasenia = sc.nextLine().trim();
						if (gusuario.updateContrasenia(nuevaContrasenia, u.getId())) {
							System.out.println("\nSe han realizado los cambios.");
							if(usuario.getId() == u.getId()) {
								usuario.setContrasenia(nuevaContrasenia);;
							}
						} else {
							System.out.println("\n[ERROR]\tNo se ha podido realizar los cambios.");
						}
					} else if (opcion2 != -1){
						System.out.println("\n[ERROR]\tLa opcion \"" + opcion2 + "\" no existe.");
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
				if (gusuario.existeUsuario(nombreAdminAdd)) {
					Usuario u = gusuario.getUsuario(nombreAdminAdd);
					if (!u.isAdmin()) {
						if (gusuario.updateAdmin(true, u.getId())) {
							u.setAdmin(true);
							System.out.println("\nSe han concedido permisos de administrador a \"" + nombreAdminAdd + "\".");
						} else {
							System.out.println("\n[ERROR]\tNo se ha podido conceder los nuevos permisos.");
						}
					} else {
						System.out.println("\n[ERROR]\tEl usuario \"" + nombreAdminAdd + "\" ya es un administrador.");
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
				if (gusuario.existeUsuario(nombreAdminRem)) {
					Usuario u = gusuario.getUsuario(nombreAdminRem);
					
					if (u.isAdmin()) {
						if(u.getId() != 1) {
							if (gusuario.updateAdmin(false, u.getId())) {
								u.setAdmin(false);
								System.out.println("\nSe han quitado los permisos administrativos de \"" + nombreAdminRem + "\".");
								if(usuario.equals(u)) {
									opcion = 0;
									usuario = u;
								}
							} else {
								System.out.println("\n[ERROR]\tNo se ha podido conceder los nuevos permisos.");
							}
						} else {
							System.out.println("\n[ERROR]\tNo se puede quitar los permisos del administrador principal");
						}
					} else {
						System.out.println("\n[ERROR]\tEl usuario indicado no es un administrador.");
					}
				} else {
					// Si el usuario no existe
					System.out.println("\nEl usuario \"" + nombreAdminRem + "\" no existe.");
				}
				break;
				
			case 7:
				System.out.println("\n--------[ REGISTRO / LOG ]--------\n");
				System.out.println(RegistroLog.leer());
				break;
				
			case -1: break;	// Este case se usa para que el switch no haga nada cuando reciba -1 
			
			case 0: break;
			
			default: System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
				break;
			}
			
		} while (opcion != 0);
	}

	private static void configurarCuenta() throws SQLException, IOException {
		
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
				if (!gusuario.existeUsuario(nombreNuevo)) {
					if (gusuario.updateNombre(nombreNuevo, usuario.getId())) {
						System.out.println("\nSe han realizado los cambios.");					
						usuario.setNombre(nombreNuevo);
					} else {
						System.out.println("\n[ERROR]\tNo se ha podido realizar los cambios.");
					}
				} else {
					System.out.println("\n[ERROR]\tEl nombre introducido ya esta en uso por otra cuenta.");
				}
				break;
				
			case 2:
				System.out.print("Nueva contraseña: ");
				String nuevaContrasenia = sc.nextLine().trim();
				if (gusuario.updateContrasenia(nuevaContrasenia, usuario.getId())) {
					System.out.println("\nSe han realizado los cambios.");
					usuario.setContrasenia(nuevaContrasenia);
				} else {
					System.out.println("\n[ERROR]\tNo se ha podido realizar los cambios.");
				}
				System.out.println("\nSe han realizado los cambios.");
				break;
				
			case 3:
				if (!usuario.isAdmin()) {
					System.out.println("Estas seguro que quieres eliminar esta cuenta?");
					String confirmacion = sc.nextLine().trim().toLowerCase();
					
					// Le pedimos una confirmacion al usuario
					if(confirmacion.equals("si")) {
						System.out.println("Eliminando cuenta...");
						if (gusuario.removeUsuario(usuario)) {
							System.out.println("\nEl usuario ha sido eliminado.");					
							usuario = null;
							opcion = 0;
						} else {
							System.out.println("\n[ERROR]\tNo se ha podido eliminar al usuario.");
						}
					} else {
						System.out.println("Operacion cancelada.");
					}					
				} else {
					System.out.println("\n[ERROR]\tUn usuario con permisos de administrador no puede eliminarse a si mismo.");					
				}
				break;
				
			case -1: break;	// Este case se usa para que el switch no haga nada cuando reciba -1 
			
			case 0: break;
			
			default: System.out.println("\n[ERROR]\tLa opcion \"" + opcion + "\" no existe.");
				break;
			}
			
		} while (opcion != 0);
	}
	
	private static void iniciarSesion() throws SQLException, IOException {
		
		// Recogemos el nombre de usuario
		System.out.print("Nombre: ");
		String nombre = sc.nextLine().trim();
		
		if (gusuario.existeUsuario(nombre)) {
			// Si el usuario existe
			
			Usuario u = gusuario.getUsuario(nombre);
			
			// Recogemos la contraseña
			System.out.print("Contraseña: ");
			String contrasenia = sc.nextLine().trim();
			if (contrasenia.equals(u.getContrasenia())) {
				// Si la contraseña es correcta
				System.out.println("\nIniciando sesion como \"" + nombre + "\".");
				usuario = u;
			} else {
				// Si la contraseña es incorrecta
				System.out.println("\n[ERROR]\tLa contraseña es incorrecta.");
			}
		} else {
			// Si el usuario no existe
			System.out.println("\nEl usuario \"" + nombre + "\" no existe.");
		}
	}

	private static void crearCuenta() throws SQLException, IOException {
		
		// Recogemos el nombre de usuario
		System.out.print("Nombre: ");
		String nombre = sc.nextLine().trim();
		if (!gusuario.existeUsuario(nombre)) {
			// Si no existe un usuario con el nombre introducido
			
			// Recogemos la contraseña
			System.out.print("Contraseña: ");
			String contrasenia = sc.nextLine().trim();
			
			// Añadimos al nuevo usuario
			if (gusuario.addUsuario(nombre, contrasenia)) {
				usuario = gusuario.getUsuario(nombre);
				System.out.println("\nEl usuario \"" + nombre + "\" ha sido creado.");
			} else {
				System.out.println("\n[ERROR]\tHa occurido un error y no se ha podido crear el usuario.");
			}
			
		} else {
			// Si ya existe un usuario con el nombre introducido
			System.out.println("\n[ERROR]\tYa existe una cuenta con el nombre \"" + nombre + "\".");
		}
	}

	private static void cerrarSesion() {
		System.out.println("\nCerrando sesion...");
		usuario = null;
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
