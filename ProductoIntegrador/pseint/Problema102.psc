SubProceso Ordenar(n Por Referencia)
    Definir tmp, i, j, LI, LS Como Entero;
    LI <- 0;
    LS <- 3;
    i <- LI;
    Mientras i <= LS - 1 Hacer
        j <- LI;
        Mientras j <= LS - 1 Hacer
            Si n[j] > n[j + 1] Entonces
                tmp <- n[j];
                n[j] <- n[j + 1];
                n[j + 1] <- tmp;
            FinSi
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
FinSubProceso

Algoritmo Problema102
    Definir n Como Entero;
    Dimension n[4];
    Escribir Sin Saltar "Numero 1: ";
    Leer n[0];
    Escribir Sin Saltar "Numero 2: ";
    Leer n[1];
    Escribir Sin Saltar "Numero 3: ";
    Leer n[2];
    Escribir Sin Saltar "Numero 4: ";
    Leer n[3];
    Ordenar(n);
    Escribir "";
    Escribir Sin Saltar "Ordenado \n";
    Escribir "Numero 1: ", n[0];
    Escribir "Numero 2: ", n[1];
    Escribir "Numero 3: ", n[2];
    Escribir "Numero 4: ", n[3];
FinAlgoritmo
