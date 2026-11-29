Algoritmo Problema029
    Definir l Como Caracter;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Letra: ";
    Leer l;
    Si l = 'a'  O  l = 'A' Entonces
        r <- "ES VOCAL";
    SiNo
        Si l = 'e'  O  l = 'E' Entonces
            r <- "ES VOCAL";
        SiNo
            Si l = 'i'  O  l = 'I' Entonces
                r <- "ES VOCAL";
            SiNo
                Si l = 'o'  O  l = 'O' Entonces
                    r <- "ES VOCAL";
                SiNo
                    Si l = 'u'  O  l = 'U' Entonces
                        r <- "ES VOCAL";
                    SiNo
                        r <- "NO ES VOCAL";
                    FinSi
                FinSi
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
