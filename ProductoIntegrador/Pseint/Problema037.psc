Algoritmo Problema037
    Definir d1, d2, d3 Como Entero;
    Definir p Como Cadena;
    p <- "";
    Escribir Sin Saltar "Dado 1: ";
    Leer d1;
    Escribir Sin Saltar "Dado 2: ";
    Leer d2;
    Escribir Sin Saltar "Dado 3: ";
    Leer d3;
    Si d1 = 6  Y  d2 = 6  Y  d3 = 6 Entonces
        p <- "ORO";
    SiNo
        Si d1 = 6  Y  d2 = 6  O  d1 = 6  Y  d3 = 6  O  d2 = 6  Y  d3 = 6 Entonces
            p <- "PLATA";
        SiNo
            Si d1 = 6  O  d2 = 6  O  d3 = 6 Entonces
                p <- "BRONCE";
            SiNo
                p <- "PERDIO";
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Premio: ", p;
FinAlgoritmo
