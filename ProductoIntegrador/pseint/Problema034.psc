Algoritmo Problema034
    Definir c, n Como Caracter;
    Definir mp Como Entero;
    mp <- 0;
    Escribir Sin Saltar "Colegio: ";
    Leer c;
    Escribir Sin Saltar "Nivel: ";
    Leer n;
    Si c = 'N' Entonces
        Si n = 'A' Entonces
            mp <- 300;
        SiNo
            Si n = 'B' Entonces
                mp <- 200;
            SiNo
                Si n = 'C' Entonces
                    mp <- 100;
                FinSi
            FinSi
        FinSi
    SiNo
        Si c = 'P' Entonces
            Si n = 'A' Entonces
                mp <- 400;
            SiNo
                Si n = 'B' Entonces
                    mp <- 300;
                SiNo
                    Si n = 'C' Entonces
                        mp <- 200;
                    FinSi
                FinSi
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Monto a pagar: ", mp;
FinAlgoritmo
