Algoritmo Problema054
    Definir n, b, d Como Entero;
    Definir flag Como Logico;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero: ";
    Leer n;
    Escribir Sin Saltar "Base: ";
    Leer b;
    flag <- Verdadero;
    Mientras n > 0 Hacer
        d <- n  MOD  10;
        n <- trunc(n / (10));
        Si d >= b Entonces
            flag <- Falso;
            Salir;
        FinSi
    FinMientras
    Si flag Entonces
        r <- "BASE CORRECTA";
    SiNo
        r <- "BASE INCORRECTA";
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
