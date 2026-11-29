Algoritmo Problema006
    Definir n, ni, r Como Entero;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    r <- n  MOD  10;
    n <- n / 10;
    ni <- r * 10;
    r <- n  MOD  10;
    n <- n / 10;
    ni <- (ni + r) * 10;
    r <- n  MOD  10;
    n <- n / 10;
    ni <- (ni + r) * 10;
    r <- n  MOD  10;
    n <- n / 10;
    ni <- (ni + r) * 10;
    ni <- ni + n;
    Escribir "";
    Escribir "Inverso: ", ni;
FinAlgoritmo
