package TresEnRaya;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {

	public static void main(String[] args) {
		ExecutorService pool = Executors.newCachedThreadPool();
		
		try (ServerSocket servidor = new ServerSocket(5000)) {
			
			while (true) {
				Socket j1 = servidor.accept();
				new PrintWriter(j1.getOutputStream(), true).println("Esperando a otro jugador...");
				Socket j2 = servidor.accept();
				pool.execute(new Partida(j1, j2));
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			pool.shutdown();
		}
		

	}


}
