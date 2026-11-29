Algoritmo Problema094
    Definir f1, f2, t Como Cadena;
    f2 <- "";
    Definir i, p Como Entero;
    Escribir Sin Saltar "Frase: ";
    Leer f1;
    p <- 0;
    i <- 0;
    Mientras i<Longitud(f1) Hacer
        Si Subcadena(f1, i+1, i+1) = " " Entonces
            t <- Subcadena(f1, p+1, p+i-p);
            p <- i + 1;
            f2 <- f2 + t;
        FinSi
        i <- i + 1;
    FinMientras
    t <- Subcadena(f1, p+1, p+i-p);
    f2 <- f2 + t;
    Escribir "";
    Escribir "Frase sin espacios: ", f2;
FinAlgoritmo
