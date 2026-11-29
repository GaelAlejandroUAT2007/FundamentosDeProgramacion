Algoritmo Problema024
    Definir a, b, c, d, x1, x2 Como Real;
    Escribir Sin Saltar "a: ";
    Leer a;
    Escribir Sin Saltar "b: ";
    Leer b;
    Escribir Sin Saltar "c: ";
    Leer c;
    d <- ((b ) ^ (2.0)) - 4.0 * a * c;
    Si a <> 0  Y  d >= 0 Entonces
        x1 <- (-b + ((d) ^ ((1.0 / 2.0)))) / (2.0 * a);
        x2 <- (-b - ((d) ^ ((1.0 / 2.0)))) / (2.0 * a);
    SiNo
        x1 <- 0;
        x2 <- 0;
    FinSi
    Escribir "";
    Escribir "x1: ", x1;
    Escribir "x2: ", x2;
FinAlgoritmo
