package TresEnRaya;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

public class SalaEspera {
	private Queue<Socket> jugadoresEsperando = new LinkedList<>();
	private ExecutorService pool;
	
	public SalaEspera(ExecutorService p) {
		this.pool = p;
	}

	private void iniciarTemporizador(Socket jugador, PrintWriter out, long tiempo) {
		pool.execute (new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				try {
					Thread.sleep(tiempo);
					
					if(jugadoresEsperando.remove(jugador)) {
						out.println("No se encontró rival. Jugarás contra un bot");
						pool.execute(new PartidaBot(jugador));
					}
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
				
			}
			
		});
	}
	
	public synchronized void gestionarJugador(Socket jugador, int opcion) {
		switch (opcion) {
		case 1:
			try {
				PrintWriter out = new PrintWriter(jugador.getOutputStream(), true);
				if (jugadoresEsperando.isEmpty()) {
					
					jugadoresEsperando.add(jugador);
					out.println("Esperando a otro jugador...");
				
					this.iniciarTemporizador(jugador, out, 30000);
					
				} else {
					Socket rival = jugadoresEsperando.poll();
					pool.execute(new Partida(rival, jugador));
					
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			break;
		case 2:
			pool.execute(new PartidaBot(jugador));
			break;
		case 3:
			try {
				jugador.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			break;
		}
	
	
	}
}
