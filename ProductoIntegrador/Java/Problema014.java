import java.util.Scanner;

public class Problema014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = sc.nextInt();
        if (n % 3 == 0 && n % 5 == 0) {
            r = "SI ES MULTIPLO DE 3 Y 5";
        }
        else {
            r = "NO ES MULTIPLO DE 3 Y 5";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
