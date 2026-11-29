import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema027 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        String l = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        switch(n) {
          case 0:
            l = "CERO";
            break;
          case 1:
            l = "UNO";
            break;
          case 2:
            l = "DOS";
            break;
          case 3:
            l = "TRES";
            break;
          case 4:
            l = "CUATRO";
            break;
          case 5:
            l = "CINCO";
            break;
          case 6:
            l = "SEIS";
            break;
          case 7:
            l = "SIETE";
            break;
          case 8:
            l = "OCHO";
            break;
          case 9:
            l = "NUEVE";
            break;
        }
        System.out.println();
        System.out.println("Letra: " + l);
    }
}
