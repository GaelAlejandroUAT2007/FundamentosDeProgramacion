Algoritmo Problema068
    Definir n, i Como Entero;
    Definir flag Como Logico;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero: ";
    Leer n;
    flag <- Verdadero;
    i <- 2;
    i <- 2;
    Mientras i<=n/2 Hacer
        Si n  MOD  i = 0 Entonces
            flag <- Falso;
            Salir;
        FinSi
        i <- i + 1;
    FinMientras
    Si flag Entonces
        r <- "ES PRIMO";
    SiNo
        r <- "NO ES PRIMO";
    FinSi
    Escribir "";
    Escribir "Respuesta: ", r;
FinAlgoritmo
