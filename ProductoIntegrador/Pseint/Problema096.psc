SubProceso s <- Sumar(Num1, Num2)
    Definir s Como Entero;
    s <- Num1 + Num2;
FinSubProceso

Algoritmo Problema096
    Definir n1, n2, s Como Entero;
    Escribir Sin Saltar "Numero 1: ";
    Leer n1;
    Escribir Sin Saltar "Numero 2: ";
    Leer n2;
    s <- Sumar(n1, n2);
    Escribir "";
    Escribir "Suma: ", s;
FinAlgoritmo
