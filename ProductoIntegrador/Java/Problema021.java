import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema021 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = 0;
        String c = "";
        System.out.print("Temperatura: ");
        t = Integer.parseInt(br.readLine().trim());
        if (t < 10) {
            c = "FRIO";
        }
        else {
            if (t >= 10 && t <= 20) {
                c = "NUBLADO";
            }
            else {
                if (t >= 21 && t <= 30) {
                    c = "CALOR";
                }
                else {
                    c = "TROPICAL";
                }
            }
        }
        System.out.println();
        System.out.println("Clima: " + c);
    }
}
