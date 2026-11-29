SubProceso c <- CantidadDigitos(num)
    Definir c Como Entero;
    c <- 0;
    Mientras num > 0 Hacer
        num <- num / 10;
        c <- c + (1);
    FinMientras
FinSubProceso

Algoritmo Problema099
    Definir n, c Como Entero;
    c <- 0;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    c <- CantidadDigitos(n);
    Escribir "";
    Escribir "Cant. Digitos: ", c;
FinAlgoritmo
