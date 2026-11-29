Algoritmo Problema072
    Definir m, i Como Entero;
    m <- 0;
    Definir n Como Entero;
    Dimension n[5];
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
    i <- 0;
    Mientras i <= 4 Hacer
        Si n[i] > m Entonces
            m <- n[i];
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Mayor: ", m;
FinAlgoritmo
