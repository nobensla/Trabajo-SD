package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Lectura {
	
	public static int leerNumero(String n) {
		try {
			return Integer.parseInt(n);
		} catch (NumberFormatException e) {
			return -1;
		}
	}
	
	public static String leer(BufferedReader in, PrintWriter rival) {
		try{
			String linea = in.readLine();
			if (linea == null) {
				rival.println("Tu rival ha abandonado la partida");
				return null;
			}
			return linea;
		} catch (IOException e) {
			rival.println("Tu rival ha abandonado la partida");
			return null;
		}
	
	}
}
