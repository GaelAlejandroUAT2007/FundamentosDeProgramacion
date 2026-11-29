Algoritmo Problema036
    Definir c, p, precio Como Entero;
    precio <- 0;
    Escribir Sin Saltar "Calidad: ";
    Leer c;
    Escribir Sin Saltar "Producto: ";
    Leer p;
    Segun c Hacer
        1:
            Segun p Hacer
                1:
                    precio <- 5000;
                2:
                    precio <- 4500;
                3:
                    precio <- 4000;
            FinSegun
        2:
            Segun p Hacer
                1:
                    precio <- 4500;
                2:
                    precio <- 4000;
                3:
                    precio <- 3500;
            FinSegun
        3:
            Segun p Hacer
                1:
                    precio <- 4000;
                2:
                    precio <- 3500;
                3:
                    precio <- 3000;
            FinSegun
    FinSegun
    Escribir "";
    Escribir "Precio: ", precio;
FinAlgoritmo
