import java.util.Scanner;

public class Problema015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = sc.nextInt();
        if (n % 2 == 0) {
            r = "PAR";
        }
        else {
            r = "IMPAR";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
