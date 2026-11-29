import java.util.Scanner;

public class Problema031 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = 0;
        String c = "";
        System.out.print("Promedio: ");
        p = sc.nextInt();
        if (p >= 0 && p <= 5) {
            c = "PESIMO";
        }
        else if (p >= 6 && p <= 10) {
            c = "MALO";
        }
        else if (p >= 11 && p <= 14) {
            c = "REGULAR";
        }
        else if (p >= 15 && p <= 17) {
            c = "BUENO";
        }
        else if (p >= 18 && p <= 20) {
            c = "EXCELENTE";
        }
        System.out.println();
        System.out.println("Categoria: " + c);
    }
}
