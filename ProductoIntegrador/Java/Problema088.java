import java.util.Scanner;

public class Problema088 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = ' ';
        int a = 0;
        System.out.print("Caracter: ");
        c = sc.next().charAt(0);
        a = (int) c;
        System.out.println();
        System.out.println("ASCII: " + a);
    }
}
