package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class RegistroLog {

	// Metodos
	public static void escribir(String registro) throws IOException {
		// Declaracion de fichero
		File file = new File("log.txt");
		
		// FileWriter
		FileWriter fw = new FileWriter(file, true);
		BufferedWriter bw = new BufferedWriter(fw);
		
		bw.write(registro + "\n\n");
		
		// Cerrar el fichero
		bw.close();
		fw.close();
	}
	
	public static String leer() throws IOException {
		String result = "";
		
		// Declaracion de fichero
		File file = new File("log.txt");
		
		// FileWriter
		FileReader fr = new FileReader(file);
		BufferedReader br = new BufferedReader(fr);
		
		String linea = br.readLine();
		while(linea != null) {
			result = result + linea + "\n";
			linea = br.readLine();
		}
		
		// Cerrar el fichero
		br.close();
		fr.close();
		
		return result;
	}
	
}
