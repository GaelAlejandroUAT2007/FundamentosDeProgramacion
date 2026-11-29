Algoritmo Problema069
    Definir n, c, i, j Como Entero;
    c <- 0;
    Definir flag Como Logico;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    i <- 2;
    Mientras i<=n Hacer
        flag <- Verdadero;
        j <- 2;
        Mientras j <= i / 2 Hacer
            Si i  MOD  j = 0 Entonces
                flag <- Falso;
                Salir;
            FinSi
            j  <- j  + 1;
        FinMientras
        Si flag Entonces
            c <- c + (1);
            flag <- Verdadero;
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cantidad: ", c;
FinAlgoritmo
