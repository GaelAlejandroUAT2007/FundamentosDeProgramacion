import java.util.Scanner;

public class Problema037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d1 = 0;
        int d2 = 0;
        int d3 = 0;
        String p = "";
        System.out.print("Dado 1: ");
        d1 = sc.nextInt();
        System.out.print("Dado 2: ");
        d2 = sc.nextInt();
        System.out.print("Dado 3: ");
        d3 = sc.nextInt();
        if (d1 == 6 && d2 == 6 && d3 == 6) {
            p = "ORO";
        }
        else if (d1 == 6 && d2 == 6 || d1 == 6 && d3 == 6 || d2 == 6 && d3 == 6) {
            p = "PLATA";
        }
        else if (d1 == 6 || d2 == 6 || d3 == 6) {
            p = "BRONCE";
        }
        else {
            p = "PERDIO";
        }
        System.out.println();
        System.out.println("Premio: " + p);
    }
}
