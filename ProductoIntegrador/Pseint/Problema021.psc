Algoritmo Problema021
    Definir t Como Entero;
    Definir c Como Cadena;
    Escribir Sin Saltar "Temperatura: ";
    Leer t;
    Si t < 10 Entonces
        c <- "FRIO";
    SiNo
        Si t >= 10  Y  t <= 20 Entonces
            c <- "NUBLADO";
        SiNo
            Si t >= 21  Y  t <= 30 Entonces
                c <- "CALOR";
            SiNo
                c <- "TROPICAL";
            FinSi
        FinSi
    FinSi
    Escribir "";
    Escribir "Clima: ", c;
FinAlgoritmo
