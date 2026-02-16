package operacionesarrays;

public class tablero {
    public static void main(String[] args) {

        int[][] tablero = new int[8][8]; // matriz 8x8

        // Rellenar el tablero con valores (por ejemplo, 0)
        for (int i = 0; i < 8; i++) {          // filas
            for (int j = 0; j < 8; j++) {      // columnas
                tablero[i][j] = 0;
            }
        }

        // Imprimir el tablero
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}

