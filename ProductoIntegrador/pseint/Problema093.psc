Algoritmo Problema093
    Definir f, l Como Cadena;
    Definir c, i Como Entero;
    c <- 0;
    Escribir Sin Saltar "Frase: ";
    Leer f;
    Escribir Sin Saltar "Letra: ";
    Leer l;
    i <- 0;
    Mientras i<=Longitud(f)-1 Hacer
        Si Mayusculas(f[i])=Mayusculas(l[0]) Entonces
            c <- c + 1;
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cantidad: ", c;
FinAlgoritmo
