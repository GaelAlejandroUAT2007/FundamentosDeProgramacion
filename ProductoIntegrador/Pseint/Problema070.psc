Algoritmo Problema070
    Definir n, d, i, r Como Entero;
    r <- 0;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    Escribir Sin Saltar "Divisor: ";
    Leer d;
    i <- n - 1;
    Mientras i >= 1 Hacer
        Si i  MOD  d = 0 Entonces
            r <- i;
            Salir;
        FinSi
        i <- i - (1);
    FinMientras
    Escribir "";
    Escribir "Respuesta: ", r;
FinAlgoritmo
