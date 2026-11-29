import java.util.Scanner;

public class Problema026 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        String e = "";
        System.out.print("Numero: ");
        n = sc.nextInt();
        switch(n) {
          case 1:
            e = "VERANO";
            break;
          case 2:
            e = "OTOÑO";
            break;
          case 3:
            e = "INVIERNO";
            break;
          case 4:
            e = "PRIMAVERA";
            break;
        }
        System.out.println();
        System.out.println("Estacion: " + e);
    }
}
