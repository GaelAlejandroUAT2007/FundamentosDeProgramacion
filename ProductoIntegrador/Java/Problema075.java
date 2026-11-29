import java.util.Scanner;

public class Problema075 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nb = 0;
        int p = 0;
        int i = 0;
        String r = "";
        int[] n = new int[7];
        System.out.print("Numero 1: ");
        n[0] = sc.nextInt();
        System.out.print("Numero 2: ");
        n[1] = sc.nextInt();
        System.out.print("Numero 3: ");
        n[2] = sc.nextInt();
        System.out.print("Numero 4: ");
        n[3] = sc.nextInt();
        System.out.print("Numero 5: ");
        n[4] = sc.nextInt();
        System.out.print("Numero 6: ");
        n[5] = sc.nextInt();
        System.out.print("Numero 7: ");
        n[6] = sc.nextInt();
        System.out.print("Numero a buscar: ");
        nb = sc.nextInt();
        r = "NO EXISTE";
        p = -1;
        for (i = 0 ; i <=6; i++) {
            if (n[i] == nb) {
                r = "EXISTE";
                p = i;
                break;
            }
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
        System.out.println("Posicion: " + p);
    }
}
