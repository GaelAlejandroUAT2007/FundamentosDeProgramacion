import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema096 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n1 = 0;
        int n2 = 0;
        int s = 0;
        System.out.print("Numero 1: ");
        n1 = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        n2 = Integer.parseInt(br.readLine().trim());
        s = Sumar(n1, n2);
        System.out.println();
        System.out.println("Suma: " + s);
    }

    public static int Sumar(int Num1, int Num2) {
        int s = 0;
        s = Num1 + Num2;
        return s;
    }
}
