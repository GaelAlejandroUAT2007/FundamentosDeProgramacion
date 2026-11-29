Algoritmo Problema089
    Definir l Como Caracter;
    Definir r Como Cadena;
    Escribir Sin Saltar "Letra: ";
    Leer l;
    l <- Mayusculas(l);
    Si l = 'A' Entonces
        r <- "ES VOCAL";
    SiNo
        Si l = 'E' Entonces
            r <- "ES VOCAL";
        SiNo
            Si l = 'I' Entonces
                r <- "ES VOCAL";
            SiNo
                Si l = 'O' Entonces
                    r <- "ES VOCAL";
                SiNo
                    Si l = 'U' Entonces
                        r <- "ES VOCAL";
                    SiNo
                        r <- "NO ES VOCAL";
                    FinSi
                FinSi
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Respuesta: ", r;
FinAlgoritmo
