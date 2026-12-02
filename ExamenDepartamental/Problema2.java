public class Problema2 {
    public static void main(String[] args) {
        char[][] arbol = new char[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i <= 2 && (j >= 4 - i && j <= 4 + i)) {
                    arbol[i][j] = '*';
                } else if (i >= 3 && i <= 6 && (j >= 6 - i && j <= 2 + i)) {
                    arbol[i][j] = '*';
                } else if (i >= 7 && (j >= 3 && j <= 5)) {
                    arbol[i][j] = '*';
                } else {
                    arbol[i][j] = ' ';
                }
            }
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(arbol[i][j]);
            }
            System.out.println();
        }
    }
}fg