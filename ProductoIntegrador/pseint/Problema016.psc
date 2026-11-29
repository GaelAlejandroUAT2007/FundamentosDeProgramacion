Algoritmo Problema016
    Definir n1, n2, n3, m Como Entero;
    Escribir Sin Saltar "Numero 1: ";
    Leer n1;
    Escribir Sin Saltar "Numero 2: ";
    Leer n2;
    Escribir Sin Saltar "Numero 3: ";
    Leer n3;
    Si n1 > n2 Entonces
        Si n1 > n3 Entonces
            m <- n1;
        SiNo
            m <- n3;
        FinSi
    SiNo
        Si n2 > n3 Entonces
            m <- n2;
        SiNo
            m <- n3;
        FinSi
    FinSi
    Escribir "";
    Escribir "Mayor: ", m;
FinAlgoritmo
