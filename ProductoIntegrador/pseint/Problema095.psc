Algoritmo Problema095
    Definir f1, f2, c Como Cadena;
    f2 <- "";
    Definir i Como Entero;
    Escribir Sin Saltar "Frase: ";
    Leer f1;
    i <- 0;
    Mientras i<=Longitud(f1)-1 Hacer
        c <- Subcadena(f1, i+1, i+1);
        Si c = " " Entonces
            c <- "*";
        FinSi
        f2 <- f2 + (c);
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Frase encriptada: ", f2;
FinAlgoritmo
