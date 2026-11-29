Algoritmo Problema047
    Definir d, m, n Como Entero;
    m <- 0;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    Mientras n > 0 Hacer
        d <- n  MOD  10;
        Si d > m Entonces
            m <- d;
        FinSi
        n <- trunc(n / (10));
    FinMientras
    Escribir "";
    Escribir "Digito mayor: ", m;
FinAlgoritmo
