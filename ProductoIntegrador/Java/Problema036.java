import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema036 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int c = 0;
        int p = 0;
        int precio = 0;
        System.out.print("Calidad: ");
        c = Integer.parseInt(br.readLine().trim());
        System.out.print("Producto: ");
        p = Integer.parseInt(br.readLine().trim());
        switch(c) {
          case 1:
            switch(p) {
              case 1:
                precio = 5000;
                break;
              case 2:
                precio = 4500;
                break;
              case 3:
                precio = 4000;
                break;
            }
            break;
          case 2:
            switch(p) {
              case 1:
                precio = 4500;
                break;
              case 2:
                precio = 4000;
                break;
              case 3:
                precio = 3500;
                break;
            }
            break;
          case 3:
            switch(p) {
              case 1:
                precio = 4000;
                break;
              case 2:
                precio = 3500;
                break;
              case 3:
                precio = 3000;
                break;
            }
        }
        System.out.println();
        System.out.println("Precio: " + precio);
    }
}
