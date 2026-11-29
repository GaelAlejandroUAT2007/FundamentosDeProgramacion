Algoritmo Problema008
    Definir c, r, t, i, m Como Real;
    Escribir Sin Saltar "Capital: ";
    Leer c;
    Escribir Sin Saltar "Tasa de interes: ";
    Leer r;
    Escribir Sin Saltar "Tiempo: ";
    Leer t;
    m <- (((1 + r / 100)) ^ (t)) * c;
    i <- m - c;
    Escribir "";
    Escribir "Interes: ", i;
    Escribir "Monto: ", m;
FinAlgoritmo
