import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[][] A = new int[6][6];

        
        for (int i = 0; i <= 5; i++) {
            for (int j = 0; j <= 5; j++) {
                System.out.print("A[" + i + "," + j + "] = ");
                A[i][j] = Integer.parseInt(br.readLine());
            }
        }

        int sumaPrincipal = 0;
        int sumaSecundaria = 0;
        int mayor = A[0][0];
        int filaMayor = 0;
        int columnaMayor = 0;

        
        for (int i = 0; i <= 5; i++) {
            int sumaFila = 0;
            for (int j = 0; j <= 5; j++) {
                sumaFila = sumaFila + A[i][j];

                if (A[i][j] > mayor) {
                    mayor = A[i][j];
                    filaMayor = i;
                    columnaMayor = j;
                }
                if (i == j) {
                    sumaPrincipal = sumaPrincipal + A[i][j];
                }
                if ((i + j) == 5) {
                    sumaSecundaria = sumaSecundaria + A[i][j];
                }
            }
            System.out.println("Suma fila " + (i + 1) + " = " + sumaFila);
        }

      
        for (int j = 0; j <= 5; j++) {
            int sumaColumna = 0;
            for (int i = 0; i <= 5; i++) {
                sumaColumna = sumaColumna + A[i][j];
            }
            System.out.println("Suma columna " + (j + 1) + " = " + sumaColumna);
        }

        System.out.println("Diagonal principal = " + sumaPrincipal);
        System.out.println("Diagonal secundaria = " + sumaSecundaria);
        System.out.println("Mayor = " + mayor);
        System.out.println("Posicion = (" + filaMayor + "," + columnaMayor + ")");
    }
}