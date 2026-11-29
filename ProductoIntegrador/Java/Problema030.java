import java.util.Scanner;

public class Problema030 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = 0;
        String e = "";
        System.out.print("Mes: ");
        m = sc.nextInt();
        switch(m) {
          case 1:
          case 2:
          case 3:
            e = "VERANO";
            break;
          case 4:
          case 5:
          case 6:
            e = "OTOÑO";
            break;
          case 7:
          case 8:
          case 9:
            e = "INVIERNO";
            break;
          case 10:
          case 11:
          case 12:
            e = "PRIMAVERA";
            break;
        }
        System.out.println();
        System.out.println("Estacion: " + e);
    }
}
