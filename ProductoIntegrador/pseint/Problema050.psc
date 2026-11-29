Algoritmo Problema050
    Definir t, d, s, n Como Entero;
    s <- 0;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero: ";
    Leer n;
    t <- n;
    Mientras t > 0 Hacer
        d <- t  MOD  10;
        t <- trunc(t / (10));
        s <- (int)(s + ((d) ^ (3.0)));
    FinMientras
    Si n = s Entonces
        r <- "CUBO PERFECTO";
    SiNo
        r <- "NO ES CUBO PERFECTO";
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
