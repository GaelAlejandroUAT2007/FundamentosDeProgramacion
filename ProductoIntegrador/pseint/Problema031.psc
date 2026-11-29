Algoritmo Problema031
    Definir p Como Entero;
    Definir c Como Cadena;
    c <- "";
    Escribir Sin Saltar "Promedio: ";
    Leer p;
    Si p >= 0  Y  p <= 5 Entonces
        c <- "PESIMO";
    SiNo
        Si p >= 6  Y  p <= 10 Entonces
            c <- "MALO";
        SiNo
            Si p >= 11  Y  p <= 14 Entonces
                c <- "REGULAR";
            SiNo
                Si p >= 15  Y  p <= 17 Entonces
                    c <- "BUENO";
                SiNo
                    Si p >= 18  Y  p <= 20 Entonces
                        c <- "EXCELENTE";
                    FinSi
                FinSi
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Categoria: ", c;
FinAlgoritmo
