package TresEnRaya;

import java.util.ArrayList;
import java.util.List;

public class Tablero {

	private char[][] tablero;
	
	public Tablero() {
		this.tablero = new char[3][3];
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j ++) {
				this.tablero[i][j] = ' ';
			}
		}
	}
	
	public boolean ponerMarca (int fila, int columna, char marca) {
		if (fila < 1 || fila > 3 || columna < 1 || columna > 3 ) return false;
		if (this.tablero[fila-1][columna-1] != ' ') return false;
		this.tablero[fila-1][columna-1] = marca;
		return true;
	}
	
	public boolean hayGanador(char marca) {
		
		// Filas
		for (int i = 0; i < 3; i++) {
			if (this.tablero[i][0] == marca && this.tablero[i][1] == marca && this.tablero[i][2] == marca) {
				return true;
			}
		}
		// Columnas
		for (int j = 0; j < 3; j++) {
			if (this.tablero[0][j] == marca && this.tablero[1][j] == marca && this.tablero[2][j] == marca) {
				return true;
			}
		}
		// Diagonales
		if (this.tablero[0][0] == marca && this.tablero[1][1] == marca && this.tablero[2][2] == marca) return true;
		if (this.tablero[0][2] == marca && this.tablero[1][1] == marca && this.tablero[2][0] == marca) return true;
		return false;
	}
	
	public boolean estaLleno() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j ++) {
				if (this.tablero[i][j] == ' ') return false;
			}
		}
		return true;
	}
	
	public List<int[]> casillasVacias(){
		List<int[]> vacias = new ArrayList<>();
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (this.tablero[i][j] == ' ') {
					vacias.add(new int[]{i, j});
				}
			}
		}
		return vacias;
	}
	@Override
	public String toString() {
		
		String resultado = "";
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j ++) {
				resultado += this.tablero[i][j];
				if (j == 0 || j == 1) {
					resultado += " | ";
				} else {
					resultado += "\n";
				}
			}
			if (i == 0 || i == 1) {
				resultado += "---------\n";
			}
		}
		
		return resultado;
	}
	
	
}
