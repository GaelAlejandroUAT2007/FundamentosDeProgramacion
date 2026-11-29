Algoritmo Problema030
    Definir m Como Entero;
    Definir e Como Cadena;
    e <- "";
    Escribir Sin Saltar "Mes: ";
    Leer m;
    Segun m Hacer
        1, 2, 3:
            e <- "VERANO";
        4, 5, 6:
            e <- "OTOÑO";
        7, 8, 9:
            e <- "INVIERNO";
        10, 11, 12:
            e <- "PRIMAVERA";
    FinSegun
    Escribir "";
    Escribir "Estacion: ", e;
FinAlgoritmo
