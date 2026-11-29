Algoritmo Problema052
    Definir n, i, d, t Como Entero;
    i <- 0;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero: ";
    Leer n;
    t <- n;
    Mientras t > 0 Hacer
        d <- t  MOD  10;
        t <- t / 10;
        i <- i * 10 + d;
    FinMientras
    Si n = i Entonces
        r <- "ES CAPICUA";
    SiNo
        r <- "NO ES CAPICUA";
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
