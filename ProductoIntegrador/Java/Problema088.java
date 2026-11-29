import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema088 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char c = ' ';
        int a = 0;
        System.out.print("Caracter: ");
        c = br.readLine().trim().charAt(0);
        a = (int) c;
        System.out.println();
        System.out.println("ASCII: " + a);
    }
}
