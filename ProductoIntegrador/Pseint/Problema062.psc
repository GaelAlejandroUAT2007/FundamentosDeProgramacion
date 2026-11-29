Algoritmo Problema062
    Definir n, s, i Como Entero;
    s <- 0;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero: ";
    Leer n;
    i <- 1;
    Mientras i <= n / 2 Hacer
        Si n  MOD  i = 0 Entonces
            s <- s + (i);
        FinSi
        i <- i + 1;
    FinMientras
    Si n = s Entonces
        r <- "PERFECTO";
    SiNo
        r <- "NO ES PERFECTO";
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
