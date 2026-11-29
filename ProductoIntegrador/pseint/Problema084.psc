Algoritmo Problema084
    Definir tmp, i, j, LS Como Entero;
    Definir n Como Entero;
    Dimension n[3,2];
    Escribir Sin Saltar "Numero (0,0): ";
    Leer n[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer n[0,1];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer n[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer n[1,1];
    Escribir Sin Saltar "Numero (2,0): ";
    Leer n[2,0];
    Escribir Sin Saltar "Numero (2,1): ";
    Leer n[2,1];
    LS <- 2;
    i <- 0;
    Mientras i<=LS - 1 Hacer
        j <- 0;
        Mientras j<=LS - 1 Hacer
            Si n[j][0] > n[j + 1][0] Entonces
                tmp <- n[j,0];
                n[j,0] <- n[j + 1,0];
                n[j + 1,0] <- tmp;
            FinSi
            Si n[j][1] > n[j + 1][1] Entonces
                tmp <- n[j,1];
                n[j,1] <- n[j + 1,1];
                n[j + 1,1] <- tmp;
            FinSi
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir Sin Saltar "Ordenado por columnas\n";
    Escribir "Numero (0,0): ", n[0][0];
    Escribir "Numero (0,1): ", n[0][1];
    Escribir "Numero (1,0): ", n[1][0];
    Escribir "Numero (1,1): ", n[1][1];
    Escribir "Numero (2,0): ", n[2][0];
    Escribir "Numero (2,1): ", n[2][1];
FinAlgoritmo
