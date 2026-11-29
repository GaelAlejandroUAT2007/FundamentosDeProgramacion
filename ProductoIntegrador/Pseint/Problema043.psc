Algoritmo Problema043
    Definir i, ni, nf, cp Como Entero;
    cp <- 0;
    Escribir Sin Saltar "Num. Inicial: ";
    Leer ni;
    Escribir Sin Saltar "Num. Final: ";
    Leer nf;
    i <- ni + 1;
    Mientras i < nf Hacer
        Si i  MOD  2 = 0 Entonces
            cp <- cp + (1);
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cant. Pares: ", cp;
FinAlgoritmo
