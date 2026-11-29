Algoritmo Problema048
    Definir i, n1, n2, s1, s2 Como Entero;
    s1 <- 0;
    s2 <- 0;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero 1: ";
    Leer n1;
    Escribir Sin Saltar "Numero 2: ";
    Leer n2;
    i <- 1;
    Mientras i <= n1 / 2 Hacer
        Si n1  MOD  i = 0 Entonces
            s1 <- s1 + (i);
        FinSi
        i <- i + 1;
    FinMientras
    i <- 1;
    Mientras i <= n2 / 2 Hacer
        Si n2  MOD  i = 0 Entonces
            s2 <- s2 + (i);
        FinSi
        i <- i + 1;
    FinMientras
    Si n1 = s2  Y  n2 = s1 Entonces
        r <- "SON AMIGOS";
    SiNo
        r <- "NO SON AMIGOS";
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
