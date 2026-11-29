Algoritmo Problema058
    Definir i, ni, nf, cp Como Entero;
    cp <- 0;
    Escribir Sin Saltar "Num. Inicial: ";
    Leer ni;
    Escribir Sin Saltar "Num. Final: ";
    Leer nf;
    ni <- ni + 1;
    nf <- nf - 1;
    i <- ni;
    Mientras i <= nf Hacer
        Si i  MOD  2 = 0 Entonces
            cp <- cp + (1);
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cant. Pares: ", cp;
FinAlgoritmo
