package app;

import java.util.Scanner;

import model.User;
import util.GestionUsuarios;

public class AppAdmin {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // Instanciamos Scanner
		
		// Programa
		int opcion = -1;	// Si es 0 se cierra el programa
		do {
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
				gestionarUsuarios(sc);
				break;
			case 2:
				gestionarFormularios(sc);
				break;
			case 3:
				gestionarActividades(sc);
				break;
			case 4:
				gestionarAnimales(sc);
				break;
			case 5:
				gestionarComidas(sc);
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
				"--------[ MENU ADMIN ]--------\n\n" +
				"1 : Gestionar usuarios\n" +
				"2 : Gestionar formularios\n" +
				"3 : Gestionar actividades\n" +
				"4 : Gestionar animales\n" +
				"5 : Gestionar comidas\n" +
				"0 : Salir\n");
	}
	
	private static void gestionarUsuarios(Scanner sc) {
		GestionUsuarios gu = new GestionUsuarios();
		
		int opcion = -1;
		do {
			System.out.println(
					"\n1 : Crear un usuario\n" +
					"2 : Eliminar a un usuario\n" +
					"3 : Mostrar usuarios\n" +
					"4 : Mostrar el historial de usuarios\n" +
					"0 : Salir\n");
			
			System.out.print(">> ");
			try {
				opcion = sc.nextInt();
				sc.nextLine();
			} catch (Exception e) {
				sc.nextLine();
				System.out.println("[ERROR]\tEl menu solo puede recibir numeros enteros.\n");
			}
			
			switch(opcion) {
			case 1:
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
				}
				break;
				
			case 2:
				System.out.print("Introduce el usuario que deseas eliminar: ");
				String uNombreEliminar = sc.nextLine().trim();
				
				User uEliminar = new User(uNombreEliminar, null);
				if(gu.getUsuarios().contains(new User(uNombreEliminar, null))) {
					gu.removeUser(uEliminar);
					System.out.println("El usuario \"" + uNombreEliminar + "\" ha sido eliminado.");
				} else {
					System.out.println("[ERROR]\tEl usuario \"" + uNombreEliminar + "\" no existe.");
				}
				break;
				
			case 3:
				if(gu.getUsuarios().size() != 0) {
					System.out.println("\n--------[ USUARIOS ]--------\n");
					for(int i=0; i<gu.getUsuarios().size(); i++) {
						User u = gu.getUsuarios().get(i);
						System.out.println(i + ".\t" + u.getName());
					}
				} else {
					System.out.println("No existen usuarios.");
				}
				break;
				
			case 4:
				if(gu.getHistorialUsuarios().size() != 0) {
					System.out.println("\n--------[ HISTORIAL USUARIOS ]--------\n");
					for(int i=0; i<gu.getHistorialUsuarios().size(); i++) {
						User u = gu.getHistorialUsuarios().get(i);
						System.out.println(i + ".\t" + u.getName());
					}
				} else {
					System.out.println("No existen usuarios.");
				}
				break;
				
			case 0:
				break;
				
			case -1:
				break;
				
			default:
				System.out.println("[ERROR]\tLa opcion \"" + opcion + "\" no existe.\n");
				break;
			}
		} while(opcion != 0);
		
	}

	private static void gestionarFormularios(Scanner sc) {
		// TODO Auto-generated method stub
		
	}

	private static void gestionarActividades(Scanner sc) {
		// TODO Auto-generated method stub
		
	}

	private static void gestionarAnimales(Scanner sc) {
		// TODO Auto-generated method stub
		
	}

	private static void gestionarComidas(Scanner sc) {
		// TODO Auto-generated method stub
		
	}

}
