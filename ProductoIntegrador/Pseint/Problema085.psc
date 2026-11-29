Algoritmo Problema085
    Definir tmp, i, j, x, LS Como Entero;
    Definir n Como Entero;
    Dimension n[3,3];
    Definir o Como Entero;
    Dimension o[9];
    Escribir Sin Saltar "Numero (0,0): ";
    Leer n[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer n[0,1];
    Escribir Sin Saltar "Numero (0,2): ";
    Leer n[0,2];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer n[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer n[1,1];
    Escribir Sin Saltar "Numero (1,2): ";
    Leer n[1,2];
    Escribir Sin Saltar "Numero (2,0): ";
    Leer n[2,0];
    Escribir Sin Saltar "Numero (2,1): ";
    Leer n[2,1];
    Escribir Sin Saltar "Numero (2,2): ";
    Leer n[2,2];
    x <- 0;
    i <- 0;
    Mientras i<=2 Hacer
        j <- 0;
        Mientras j<=2 Hacer
            o[x] <- n[i,j];
            x <- x + 1;
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    LS <- 9 - 1;
    i <- 0;
    Mientras i<=LS - 1 Hacer
        j <- 0;
        Mientras j <= LS - 1 Hacer
            Si o[j] > o[j + 1] Entonces
                tmp <- o[j + 1];
                o[j + 1] <- o[j];
                o[j] <- tmp;
            FinSi
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    x <- 0;
    i <- 0;
    Mientras i<=2 Hacer
        j <- 0;
        Mientras j<=2 Hacer
            n[i,j] <- o[x];
            x <- x + 1;
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir Sin Saltar "Ordenado\n";
    Escribir "Numero (0,0): ", n[0][0];
    Escribir "Numero (0,1): ", n[0][1];
    Escribir "Numero (0,2): ", n[0][2];
    Escribir "Numero (1,0): ", n[1][0];
    Escribir "Numero (1,1): ", n[1][1];
    Escribir "Numero (1,2): ", n[1][2];
    Escribir "Numero (2,0): ", n[2][0];
    Escribir "Numero (2,1): ", n[2][1];
    Escribir "Numero (2,2): ", n[2][2];
FinAlgoritmo
