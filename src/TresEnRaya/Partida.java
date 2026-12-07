package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Partida implements Runnable{

	private Socket jugador1;
	private Socket jugador2;
	
	public Partida(Socket j1, Socket j2) {
		this.jugador1 = j1;
		this.jugador2 = j2;
	}
	
	@Override
	public void run() {
		
		try (PrintWriter out1 = new PrintWriter( jugador1.getOutputStream(), true);
			PrintWriter out2 = new PrintWriter( jugador2.getOutputStream(), true);
			BufferedReader in1 = new BufferedReader(new InputStreamReader(jugador1.getInputStream()));
			BufferedReader in2 = new BufferedReader(new InputStreamReader(jugador2.getInputStream()))){

			out1.println("Bienvenido al juego. Tres en Raya");
			out1.println("Eres el jugador 1 (X)");
			out2.println("Bienvenido al juego. Tres en Raya");
			out2.println("Eres el jugador 2 (O)");
			
			boolean nuevaPartida = true;
			
			while (nuevaPartida) {
				
				Tablero t = new Tablero();
				
				int turno = 1;
				char marca = 'X';
				PrintWriter out = out1;
				PrintWriter rival = out2;
				BufferedReader in = in1;
				String mensaje = "";
				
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
					entrada = leer(in, rival);
					if(entrada == null) return;
					fila = leerNumero(entrada);
					out.println("Columna: ");
					entrada = leer(in, rival);
					if(entrada == null) return;
					columna = leerNumero(entrada);
					
					// Comprobar que jugada es correcta
					boolean anyadido = t.ponerMarca(fila, columna, marca);
					
					while (!anyadido){
						out.println("Jugada incorrecta");
						
						out.println("Fila: ");
						entrada = leer(in, rival);
						if(entrada == null) return;
						fila = leerNumero(entrada);
						out.println("Columna: ");
						entrada = leer(in, rival);
						if(entrada == null) return;
						columna = leerNumero(entrada);
						
						anyadido = t.ponerMarca(fila, columna, marca);
					}
					
					// Mostrar tablero actualizado
					String tabNuevo = t.toString().replace('\n', '#');
					out1.println(tabNuevo);
					out2.println(tabNuevo);
					
					// Cambiar a turno del otro jugador
					if (turno == 1) {
						turno = 2; marca = 'O'; out = out2; rival = out1; in = in2;
					} else {
						turno = 1; marca = 'X'; out = out1; rival = out2; in = in1;
					}
				}
				
				// Mensaje de final de partida
				if (t.hayGanador('X')) {
					out1.println("HAS GANADO");
					out2.println("HAS PERDIDO");
				} else if(t.hayGanador('O')) {
					out1.println("HAS PERDIDO");
					out2.println("HAS GANADO");
				} else {
					mensaje = "EMPATE";
					out1.println(mensaje);
					out2.println(mensaje);
				}
				
				// Nueva partida?
				out1.println("Jugar de nuevo (s/n)");
				out2.println("Jugar de nuevo (s/n)");
				String[] respuestas = new String[2];
				
				Thread h1 = new Thread(new Runnable() {
					@Override
					public void run() {
						// TODO Auto-generated method stub
						try {
							respuestas[0] = in1.readLine();
						} catch (IOException e) { 
							respuestas[0] = "n";
						}
						while( respuestas[0] == null || (!respuestas[0].equals("s") && !respuestas[0].equals("n"))) {
							out1.println("Opción no válida. (s/n)");
							try {
								respuestas[0] = in1.readLine();
								if (respuestas[0] == null) { 
									respuestas[0] = "n";
								}
							} catch (IOException e) {
								respuestas[0] = "n";
								break;
							}
						}
					}
					
				});
				Thread h2 = new Thread(new Runnable() {
					@Override
					public void run() {
						// TODO Auto-generated method stub
						try {
							respuestas[1] = in2.readLine();
						} catch (IOException e) {
							respuestas[1] = "n";
						}
						while ( respuestas[1] == null ||(!respuestas[1].equals("s") && !respuestas[1].equals("n"))) {
							out2.println("Opción no válida. (s/n)");
							try {
								respuestas[1] = in2.readLine();
								if (respuestas[1] == null) {
									respuestas[1] = "n";
								}
							} catch (IOException e) {
								respuestas[1] = "n";
								break;
							}
						}
					}
					
				});
				
				h1.start();
				h2.start();
				
				try {
					h1.join();
					h2.join();
				} catch(InterruptedException e) {
					e.printStackTrace();
				}
				
				boolean quiere1 = respuestas[0].equals("s");
				boolean quiere2 = respuestas[1].equals("s");
				if(quiere1 && quiere2) {
					out1.println("Nueva Partida");
					out2.println("Nueva Partida");
				} else {
					nuevaPartida = false;
					out1.println(quiere1 ? "Tu rival no quiere jugar otra partida. Cierre de la conexión" :"Cierre de la conexión");
					out2.println(quiere2 ? "Tu rival no quiere jugar otra partida. Cierre de la conexión" :"Cierre de la conexión");
				}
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
	
	private static String leer(BufferedReader in, PrintWriter rival) {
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
