Algoritmo Problema073
    Definir d, i, c Como Entero;
    c <- 0;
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
    Escribir Sin Saltar "Divisor: ";
    Leer d;
    i <- 0;
    Mientras i <= 4 Hacer
        Si n[i]  MOD  d = 0 Entonces
            c <- c + (1);
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cantidad: ", c;
FinAlgoritmo
