Algoritmo Problema075
    Definir nb, p, i Como Entero;
    Definir r Como Cadena;
    r <- "";
    Definir n Como Entero;
    Dimension n[7];
    Escribir Sin Saltar "Numero 1: ";
    Leer n[0];
    Escribir Sin Saltar "Numero 2: ";
    Leer n[1];
    Escribir Sin Saltar "Numero 3: ";
    Leer n[2];
    Escribir Sin Saltar "Numero 4: ";
    Leer n[3];
    Escribir Sin Saltar "Numero 5: ";
    Leer n[4];
    Escribir Sin Saltar "Numero 6: ";
    Leer n[5];
    Escribir Sin Saltar "Numero 7: ";
    Leer n[6];
    Escribir Sin Saltar "Numero a buscar: ";
    Leer nb;
    r <- "NO EXISTE";
    p <- -1;
    i <- 0;
    Mientras i <=6 Hacer
        Si n[i] = nb Entonces
            r <- "EXISTE";
            p <- i;
            Salir;
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Respuesta: ", r;
    Escribir "Posicion: ", p;
FinAlgoritmo
