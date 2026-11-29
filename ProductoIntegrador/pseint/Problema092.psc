Algoritmo Problema092
    Definir p, t, u, n, c Como Cadena;
    Definir l Como Cadena;
    Escribir Sin Saltar "Nombre: ";
    Leer n;
    p <- Subcadena(n, 0+1, 0+1);
    t <- Subcadena(n, 2+1, 2+1);
    u <- Subcadena(n, Longitud(n)-1+1, Longitud(n)-1+1);
    l <- ConvertirATexto(Longitud(n));
    c <- p + t + u + l;
    Escribir "";
    Escribir "Codigo: ", c;
FinAlgoritmo
