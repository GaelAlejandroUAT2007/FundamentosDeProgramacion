Algoritmo Problema028
    Definir n1, n2, r Como Entero;
    r <- 0;
    Definir op Como Caracter;
    Escribir Sin Saltar "Operacion: ";
    Leer op;
    Escribir Sin Saltar "Numero 1: ";
    Leer n1;
    Escribir Sin Saltar "Numero 2: ";
    Leer n2;
    Si op = '+' Entonces
        r <- n1 + n2;
    SiNo
        Si op = '-' Entonces
            r <- n1 - n2;
        SiNo
            Si op = '*' Entonces
                r <- n1 * n2;
            SiNo
                Si op = '/' Entonces
                    Si n2 <> 0 Entonces
                        r <- n1 / n2;
                    SiNo
                        r <- 0;
                    FinSi
                FinSi
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
