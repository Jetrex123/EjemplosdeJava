package PracticaEnClase.TareasTrabajos;

import java.util.Scanner;

public class SudokuGenerator {

    public static int[][] tablero;
    public static char simboloSeparador = '\u25CF'; // ●
    public static char simboloVacio = '\u25A1';     // □
    public static int[] nivelesJuego = {60, 40, 20, 10};

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Selecciona el nivel del juego [0 - 3]: ");
        int nivelElegido = entrada.nextInt();

        int casillasOcultas = nivelesJuego[nivelElegido];

        tablero = generarSudoku(casillasOcultas);

        mostrarSudoku(tablero);
    }

    public static int[][] generarSudoku(int casillasOcultas) {
        int[][] tablero = new int[9][9];
        rellenarDiagonal(tablero);
        rellenarRestantes(tablero, 0, 0);
        borrarCasillas(tablero, casillasOcultas);
        return tablero;
    }

    public static void mostrarSudoku(int[][] tablero) {
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int col = 0; col < tablero[fila].length; col++) {

                String separador = (col > 0 && col % 3 == 0)
                        ? " " + simboloSeparador + " "
                        : " ";

                String valor = (tablero[fila][col] == 0)
                        ? String.valueOf(simboloVacio)
                        : Integer.toString(tablero[fila][col]);

                System.out.printf("%s%s", separador, valor);
            }
            System.out.println();

            if (fila % 3 == 2 && fila < tablero.length - 1) {
                System.out.print(" ");
                for (int col = 0; col < tablero[fila].length; col++) {
                    System.out.printf("%c ", simboloSeparador);
                    if (col % 3 == 2 && col < tablero.length - 1) {
                        System.out.printf("%c ", simboloSeparador);
                    }
                }
                System.out.println();
            }
        }
    }

    public static boolean noRepetidoEnBloque(int[][] tablero, int filaInicio, int colInicio, int numero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[filaInicio + i][colInicio + j] == numero) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void rellenarBloque(int[][] tablero, int fila, int col) {
        int numero;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                do {
                    numero = (int) (Math.random() * 9) + 1;
                } while (!noRepetidoEnBloque(tablero, fila, col, numero));
                tablero[fila + i][col + j] = numero;
            }
        }
    }

    public static boolean noRepetidoEnFila(int[][] tablero, int fila, int numero) {
        for (int col = 0; col < 9; col++) {
            if (tablero[fila][col] == numero) {
                return false;
            }
        }
        return true;
    }

    public static boolean noRepetidoEnColumna(int[][] tablero, int col, int numero) {
        for (int fila = 0; fila < 9; fila++) {
            if (tablero[fila][col] == numero) {
                return false;
            }
        }
        return true;
    }

    public static void rellenarDiagonal(int[][] tablero) {
        for (int i = 0; i < 9; i += 3) {
            rellenarBloque(tablero, i, i);
        }
    }

    public static boolean esSeguro(int[][] tablero, int fila, int col, int numero) {
        return noRepetidoEnFila(tablero, fila, numero)
                && noRepetidoEnColumna(tablero, col, numero)
                && noRepetidoEnBloque(tablero, fila - fila % 3, col - col % 3, numero);
    }

    public static boolean rellenarRestantes(int[][] tablero, int fila, int col) {
        if (fila == 9) return true;
        if (col == 9) return rellenarRestantes(tablero, fila + 1, 0);
        if (tablero[fila][col] != 0) return rellenarRestantes(tablero, fila, col + 1);

        for (int numero = 1; numero <= 9; numero++) {
            if (esSeguro(tablero, fila, col, numero)) {
                tablero[fila][col] = numero;
                if (rellenarRestantes(tablero, fila, col + 1)) return true;
                tablero[fila][col] = 0;
            }
        }
        return false;
    }

    public static void borrarCasillas(int[][] tablero, int cantidad) {
        while (cantidad > 0) {
            int idCasilla = (int) (Math.random() * 81);
            int fila = idCasilla / 9;
            int col = idCasilla % 9;

            if (tablero[fila][col] != 0) {
                tablero[fila][col] = 0;
                cantidad--;
            }
        }
    }
}
