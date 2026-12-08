package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;
import java.util.Random;

public class PartidaBot implements Runnable{

	private Socket jugador;
	
	public PartidaBot(Socket j) {
		this.jugador = j;
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		try (PrintWriter out = new PrintWriter( jugador.getOutputStream(), true);
				BufferedReader in = new BufferedReader(new InputStreamReader(jugador.getInputStream()))){
			out.println("Eres el jugador 1 (X)");
			
			boolean nuevaPartida = true;
			
			while (nuevaPartida) {
				
				Tablero t = new Tablero();
				
				int turno = 1;
				char marca = 'X';
				String mensaje = "";
				
				// Partida
				while(!t.hayGanador('X') && !t.hayGanador('O') && !t.estaLleno()) {
					int fila;
					int columna;
					String entrada;
					String tablero = t.toString().replace('\n', '#');
					
					// Mensaje de turno.
					if(turno == 1) {
						out.println("Tu turno (" + "X" + ")" + "#" + tablero);
						
						// Leer fila y columna
						out.println("Fila: ");
						entrada = in.readLine();
						if (entrada == null) return;
						fila = Lectura.leerNumero(entrada);
						out.println("Columna: ");
						entrada = in.readLine();
						if (entrada == null) return;
						columna = Lectura.leerNumero(entrada);
						
						// Comprobar que jugada es correcta
						boolean anyadido = t.ponerMarca(fila, columna, marca);
						
						while (!anyadido){
							out.println("Jugada incorrecta");
							
							out.println("Fila: ");
							entrada = in.readLine();
							if (entrada == null) return;
							fila = Lectura.leerNumero(entrada);
							out.println("Columna: ");
							entrada = in.readLine();
							if (entrada == null) return;
							columna = Lectura.leerNumero(entrada);
							
							anyadido = t.ponerMarca(fila, columna, marca);
						}
						
						// Mostrar tablero actualizado
						String tabNuevo = t.toString().replace('\n', '#');
						out.println(tabNuevo);
						
					} else {
						out.println("Turno de jugador del bot ");
						
						List<int[]> vacias = t.casillasVacias();
						int numVacias = vacias.size();
						
						Random rand = new Random();
						int posicionAleatoria = rand.nextInt(numVacias);
						
						int[] casilla = vacias.get(posicionAleatoria);
						fila = casilla[0] + 1;
						columna = casilla[1] + 1;
						
						t.ponerMarca(fila, columna, marca);
						out.println(t.toString().replace('\n', '#'));
					}
			
					
					// Cambiar a turno del otro jugador
					if (turno == 1) {
						turno = 2; marca = 'O';
					} else {
						turno = 1; marca = 'X';
					}
				}
				
				// Mensaje de final de partida
				if (t.hayGanador('X')) {
					out.println("HAS GANADO");
				} else if(t.hayGanador('O')) {
					out.println("HAS PERDIDO");
				} else {
					mensaje = "EMPATE";
					out.println(mensaje);
				}
				
				// Nueva partida?
				out.println("Jugar de nuevo (s/n)");
				String respuesta = in.readLine();
				while ( respuesta != null  && !respuesta.equals("s") && !respuesta.equals("n")) {
					out.println("Opción no válida. (s/n)");
					respuesta = in.readLine();
				}
				if (respuesta == null) return;
				
				if(respuesta.equals("s")) {
					out.println("Nueva Partida");
				} else {
					nuevaPartida = false;
					out.println("Cierre");
				}
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}


}
