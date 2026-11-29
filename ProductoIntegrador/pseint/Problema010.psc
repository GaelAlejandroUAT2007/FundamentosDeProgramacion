Algoritmo Problema010
    Definir HORA Como Entero;
    HORA <- 3600;
    Definir MINUTO Como Entero;
    MINUTO <- 60;
    Definir t, h, m, s Como Entero;
    Escribir Sin Saltar "Tiempo en segundos: ";
    Leer t;
    h <- t / HORA;
    t <- t  MOD  HORA;
    m <- t / MINUTO;
    s <- t  MOD  MINUTO;
    Escribir "";
    Escribir "Hora: ", h;
    Escribir "Minuto: ", m;
    Escribir "Segundo: ", s;
FinAlgoritmo
