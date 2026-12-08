package TresEnRaya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {

	public static void main(String[] args) {
		ExecutorService pool = Executors.newCachedThreadPool();
		SalaEspera sala = new SalaEspera(pool);
		
		try (ServerSocket servidor = new ServerSocket(5000)) {
			
			while (true) {
				Socket jugador = servidor.accept();
				
				pool.execute(new Runnable() {

					@Override
					public void run() {
						// TODO Auto-generated method stub
						try {
							BufferedReader in = new BufferedReader(new InputStreamReader(jugador.getInputStream()));
							
							String entrada = in.readLine();
							if (entrada == null) {
								jugador.close();
								return;
							}
							int o = Lectura.leerNumero(entrada);
							
							sala.gestionarJugador(jugador, o);
						} catch (IOException e) {
							e.printStackTrace();
						}
					}
					
				});
				}	
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			pool.shutdown();
		}
		

	}


}
