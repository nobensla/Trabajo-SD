package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) {
		
		try (ServerSocket servidor = new ServerSocket(5001);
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
			
			Tablero t = new Tablero();
			
			int turno = 1;
			char marca = 'X';
			PrintWriter out = out1;
			PrintWriter otro = out2;
			BufferedReader in = in1;
			
			// Partida
			while(!t.hayGanador('X') && !t.hayGanador('O') && !t.estaLleno()) {
				int fila;
				int columna;
				String entrada;
				String tablero = t.toString().replace('\n', '#');
				
				// Mensaje de turno. Mostrar tablero en caso de que sea tu turno
				if(turno == 1) {
					out1.println("Tu turno (" + "X" + ")" + "#" + tablero);
					out2.println("Turno de jugador " + turno);
				} else {
					out1.println("Turno de jugador " + turno);
					out2.println("Tu turno (" + "O" + ")" + "#" + tablero);
				}
				
				// Leer fila y columna
				out.println("Fila: ");
				entrada = in.readLine();
				fila = leerNumero(entrada);
				out.println("Columna: ");
				entrada = in.readLine();
				columna = leerNumero(entrada);
				
				// Comprobar que jugada correcta
				boolean anyadido = t.ponerMarca(fila, columna, marca);
				
				while (!anyadido){
					out.println("Jugada incorrecta");
					
					out.println("Fila: ");
					entrada = in.readLine();
					fila = leerNumero(entrada);
					out.println("Columna: ");
					entrada = in.readLine();
					columna = leerNumero(entrada);
					
					anyadido = t.ponerMarca(fila, columna, marca);
				}
				
				// Mostrar tablero con jugada, si es tu turno
				String tabNuevo = t.toString().replace('\n', '#');
//				otro.println(tabNuevo);
				out1.println(tabNuevo);
				out2.println(tabNuevo);
				
				// Cambiar a turno del otro jugador
				if (turno == 1) {
					turno = 2;
					marca = 'O';
					out = out2;
					otro = out1;
					in = in2;
				} else {
					turno = 1;
					marca = 'X';
					out = out1;
					otro = out2;
					in = in1;
				}
				
			//						turno = (turno == 1) ? 2 : 1 ;
			//						marca = (marca == 'X') ? 'O' : 'X' ;
			}
			
			// Mensaje de final de partida
			if (t.hayGanador('X')) {
				out1.println("HAS GANADO");
				out2.println("HAS PERDIDO");
			} else if(t.hayGanador('O')) {
				out1.println("HAS PERDIDO");
				out2.println("HAS GANADO");
			} else {
				out1.println("EMPATE");
				out2.println("EMPATE");
			}
					
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	private static int leerNumero(String n) {
		try {
			return Integer.parseInt(n);
		} catch (NumberFormatException e) {
			return -1;
		}
	}

}
