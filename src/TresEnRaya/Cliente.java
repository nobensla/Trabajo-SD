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
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			// Menu
			String entrada;
			int o;
			
			System.out.println("TRES EN RAYA");
			System.out.println("1. Jugar con otra persona");
			System.out.println("2. Jugar con un bot");
			System.out.println("3. Salir");
			entrada = sc.nextLine();
			o = Lectura.leerNumero(entrada);
			
			try (Socket cliente = new Socket("localhost", 5000);
					PrintWriter out = new PrintWriter(cliente.getOutputStream(), true);
					BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()))) {
			
				switch (o) {
				case 1:{
						out.println(o);
						// Mensaje de bienvenida
						String linea = in.readLine();
						if (linea.equals("Esperando a otro jugador...")) {
							System.out.println(linea);
							linea = in.readLine();
						}
						
						if (linea.contains("No se encontró rival. Jugarás contra un bot")) {
							System.out.println(linea);
							jugarConBot(sc, out, in);
							
						}else {
							System.out.println(linea);
							System.out.println(in.readLine()); // Eres jugador x
							
							//Partida
							String tableroPendiente = "" ;
							
							while (true) {
								linea = in.readLine().replace('#', '\n'); // Puede ser mensaje de turno o de final de partida
								// Mensaje de final de partida
								if (linea.equals("HAS GANADO") || linea.equals("HAS PERDIDO") || linea.equals("EMPATE")) {
									if (!tableroPendiente.isEmpty()) {
										System.out.println(tableroPendiente);
									}
									System.out.println(linea);
									System.out.println(in.readLine()); // Seguir jugando?
									out.println(sc.nextLine()); // Respuesta
									
									linea = in.readLine(); // Opcion no válida o mensaje de cierre o de nueva partida
									
									while (linea.equals("Opción no válida. (s/n)")) {
										System.out.println(linea);
										out.println(sc.nextLine());
										linea = in.readLine();
									}
									
									System.out.println(linea); // Mensaje de cierre o de nueva partida
									if (linea.contains("Cierre")) {
										break;
									}
									tableroPendiente = "";
									continue;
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
								
								linea = in.readLine(); // Mensaje de jugada incorrecta o tablero o de abandono
								if (linea.contains("Tu rival ha abandonado la partida")){
									System.out.println(linea);
									break;
								}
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
						}
						
					break;
				}
				case 2:
					out.println(o);
					jugarConBot(sc, out, in);
					break;
				case 3:
					out.println(o);
					return;
				default:
					System.out.println("Opción no válida");
					break;
				}
			} catch (UnknownHostException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			
		}
		
	}
	
	private static void jugarConBot(Scanner sc, PrintWriter out, BufferedReader in) throws IOException{
		String linea;
		String entrada;
		String tableroPendiente = "" ;
		
		System.out.println(in.readLine()); // Eres el jugador 1
		while (true) {
			linea = in.readLine().replace('#', '\n'); // Puede ser mensaje de turno o de final de partida
			// Mensaje de final de partida
			if (linea.equals("HAS GANADO") || linea.equals("HAS PERDIDO") || linea.equals("EMPATE")) {
				if (!tableroPendiente.isEmpty()) {
					System.out.println(tableroPendiente);
				}
				System.out.println(linea);
				System.out.println(in.readLine()); // Seguir jugando?
				out.println(sc.nextLine()); // Respuesta
				
				linea = in.readLine(); // Opcion no válida o mensaje de cierre o de nueva partida
				
				while (linea.equals("Opción no válida. (s/n)")) {
					System.out.println(linea);
					out.println(sc.nextLine());
					linea = in.readLine();
				}
				
				System.out.println(linea); // Mensaje de cierre o de nueva partida
				if (linea.contains("Cierre")) {
					break;
				}
				tableroPendiente = "";
				continue;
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
			
			linea = in.readLine(); // Mensaje de jugada incorrecta o tablero o de abandono
			if (linea.contains("Tu rival ha abandonado la partida")){
				System.out.println(linea);
				break;
			}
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
		
	}

}
