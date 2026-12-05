package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) {
		
		try (ServerSocket servidor = new ServerSocket(5000);
				Socket jugador1 = servidor.accept();
				Socket jugador2 = servidor.accept();
				PrintWriter out1 = new PrintWriter( jugador1.getOutputStream(), true);
				PrintWriter out2 = new PrintWriter( jugador2.getOutputStream(), true);
				BufferedReader in1 = new BufferedReader(new InputStreamReader(jugador1.getInputStream()));
				BufferedReader in2 = new BufferedReader(new InputStreamReader(jugador2.getInputStream())) ) {
					
					out1.println("Bienvenido al juego. Tres en Raya");
					out1.println("Eres el jugador 1 (X)");
					
					out2.println("Bienvenido al juego. Tres en Raya");
					out2.println("Eres el jugador 2 (O)");
				
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
