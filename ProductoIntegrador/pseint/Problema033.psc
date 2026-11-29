Algoritmo Problema033
    Definir p Como Entero;
    Definir f Como Cadena;
    f <- "";
    Escribir Sin Saltar "Puntaje: ";
    Leer p;
    Si p >= 70  Y  p <= 79 Entonces
        f <- "CIENCIAS";
    SiNo
        Si p >= 80  Y  p <= 89 Entonces
            f <- "INDUSTRIAL";
        SiNo
            Si p >= 90  Y  p <= 99 Entonces
                f <- "ELECTRONICA";
            SiNo
                Si p >= 100 Entonces
                    f <- "SISTEMAS";
                SiNo
                    f <- "NINGUNA";
                FinSi
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Facultad: ", f;
FinAlgoritmo
