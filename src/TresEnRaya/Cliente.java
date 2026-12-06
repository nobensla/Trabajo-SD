package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {

	public static void main(String[] args) {
		
		try (Socket cliente = new Socket("localhost", 5001);
				PrintWriter out = new PrintWriter(cliente.getOutputStream(), true);
				BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()))) {
			// Mensaje de bienvenida
			System.out.println(in.readLine().replace("#", "\n"));
			System.out.println(in.readLine().replace("#", "\n"));
			
			//Partida
			Scanner sc = new Scanner(System.in);
			String entrada;
			String linea;
			String tableroPendiente = "" ;
			
			while (true) {
				linea = in.readLine().replace('#', '\n'); // Puede ser mensaje de turno o de final de partida
				// Mensaje de final de partida
				if (linea.equals("HAS GANADO") || linea.equals("HAS PERDIDO") || linea.equals("EMPATE")) {
					if (!tableroPendiente.isEmpty()) {
						System.out.println(tableroPendiente);
					}
					System.out.println(linea);
					break;
				}
				System.out.println(linea); // Mensaje de turno
				
				boolean tuTurno = linea.contains("Tu turno");
				
				if (tuTurno) {
					// Lee fila y columna
					System.out.print(in.readLine()); //Fila:
					entrada = sc.nextLine();
					out.println(entrada);
					System.out.print(in.readLine()); //Columna:
					entrada = sc.nextLine();
					out.println(entrada);
				}
				
				linea = in.readLine(); // Mensaje de jugada incorrecta o tablero
				// Caso de jugada incorrecta
				while (linea.contains("Jugada incorrecta")) {
					System.out.println(linea);
					
					System.out.print(in.readLine());
					entrada = sc.nextLine();
					out.println(entrada);
					System.out.print(in.readLine());
					entrada = sc.nextLine();
					out.println(entrada);
					
					linea = in.readLine();
				}
				
				// El tablero se muestra solo si es tu turno
				if (tuTurno) {
					System.out.println(linea.replace("#", "\n"));
					tableroPendiente = "";
				} else {
					tableroPendiente = linea.replace("#", "\n");
				}
				
			}
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
