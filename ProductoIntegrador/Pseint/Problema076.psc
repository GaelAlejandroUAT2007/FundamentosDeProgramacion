Algoritmo Problema076
    Definir c, i, j Como Entero;
    c <- 0;
    Definir a Como Entero;
    Dimension a[4];
    Definir b Como Entero;
    Dimension b[4];
    Escribir Sin Saltar "Arreglo A  \n";
    Escribir Sin Saltar "===== \n";
    Escribir Sin Saltar "Numero 1: ";
    Leer a[0];
    Escribir Sin Saltar "Numero 2: ";
    Leer a[1];
    Escribir Sin Saltar "Numero 3: ";
    Leer a[2];
    Escribir Sin Saltar "Numero 4: ";
    Leer a[3];
    Escribir "";
    Escribir Sin Saltar "Arreglo B  \n";
    Escribir Sin Saltar "===== \n";
    Escribir Sin Saltar "Numero 1: ";
    Leer b[0];
    Escribir Sin Saltar "Numero 2: ";
    Leer b[1];
    Escribir Sin Saltar "Numero 3: ";
    Leer b[2];
    Escribir Sin Saltar "Numero 4: ";
    Leer b[3];
    i <- 0;
    Mientras i <=3 Hacer
        j <- 0;
        Mientras j <=3 Hacer
            Si a[i] = b[j] Entonces
                c <- c + (1);
            FinSi
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cantidad: ", c;
FinAlgoritmo
