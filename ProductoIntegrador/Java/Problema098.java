import java.util.Scanner;

public class Problema098 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = sc.nextInt();
        String[] rArr = new String[1];
        ParImpar(n, rArr);
        r = rArr[0];
        System.out.println();
        System.out.println("Resultado: " + r);
    }

    public static void ParImpar(int num, String[] res) {
        String r = "";
        if (num % 2 == 0) {
            r = "PAR";
        }
        else {
            r = "IMPAR";
        }
        res[0] = r;
    }
}
