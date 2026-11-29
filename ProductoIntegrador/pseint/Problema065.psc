Algoritmo Problema065
    Definir ni, nf, cp, cn, i Como Entero;
    cp <- 0;
    cn <- 0;
    Escribir Sin Saltar "Num. Inicial: ";
    Leer ni;
    Escribir Sin Saltar "Num. Final: ";
    Leer nf;
    i <- ni;
    Mientras i <= nf Hacer
        Si i <> 0 Entonces
            Si i < 0 Entonces
                cn <- cn + (1);
            SiNo
                cp <- cp + (1);
            FinSi
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cant. Positivo: ", cp;
    Escribir "Cant. Negativo: ", cn;
FinAlgoritmo
