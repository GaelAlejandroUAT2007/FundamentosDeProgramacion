Algoritmo Problema074
    Definir c, i, j Como Entero;
    c <- 0;
    Definir flag Como Logico;
    Definir n Como Entero;
    Dimension n[5];
    Escribir Sin Saltar "Numero 1: ";
    Leer n[0];
    Escribir Sin Saltar "Numero 2: ";
    Leer n[1];
    Escribir Sin Saltar "Numero 3: ";
    Leer n[2];
    Escribir Sin Saltar "Numero 4: ";
    Leer n[3];
    Escribir Sin Saltar "Numero 5: ";
    Leer n[4];
    i <- 0;
    Mientras i<= 4 Hacer
        flag <- Verdadero;
        j <- 2;
        Mientras j<=n[i]/2 Hacer
            Si n[i]  MOD  j = 0 Entonces
                flag <- Falso;
                Salir;
            FinSi
            j <- j + 1;
        FinMientras
        Si flag Entonces
            c <- c + (1);
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Cantidad: ", c;
FinAlgoritmo
