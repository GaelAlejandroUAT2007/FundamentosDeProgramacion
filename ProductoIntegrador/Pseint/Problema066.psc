Algoritmo Problema066
    Definir ni, nf, nm, c, i Como Entero;
    c <- 0;
    Escribir Sin Saltar "Num. Inicial: ";
    Leer ni;
    Escribir Sin Saltar "Num. Final: ";
    Leer nf;
    Escribir Sin Saltar "Num. Multiplo: ";
    Leer nm;
    i <- ni;
    Mientras i<=nf Hacer
        Si i  MOD  nm = 0 Entonces
            c <- c + (1);
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cantidad: ", c;
FinAlgoritmo
