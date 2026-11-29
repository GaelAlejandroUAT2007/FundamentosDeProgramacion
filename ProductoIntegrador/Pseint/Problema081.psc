Algoritmo Problema081
    Definir nb, i, j, p1, p2 Como Entero;
    Definir r Como Cadena;
    r <- "";
    Definir n Como Entero;
    Dimension n[4,3];
    Escribir Sin Saltar "Numero (0,0): ";
    Leer n[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer n[0,1];
    Escribir Sin Saltar "Numero (0,2): ";
    Leer n[0,2];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer n[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer n[1,1];
    Escribir Sin Saltar "Numero (1,2): ";
    Leer n[1,2];
    Escribir Sin Saltar "Numero (2,0): ";
    Leer n[2,0];
    Escribir Sin Saltar "Numero (2,1): ";
    Leer n[2,1];
    Escribir Sin Saltar "Numero (2,2): ";
    Leer n[2,2];
    Escribir Sin Saltar "Numero (3,0): ";
    Leer n[3,0];
    Escribir Sin Saltar "Numero (3,1): ";
    Leer n[3,1];
    Escribir Sin Saltar "Numero (3,2): ";
    Leer n[3,2];
    Escribir Sin Saltar "Numero a buscar: ";
    Leer nb;
    r <- "NO EXISTE";
    p1 <- -1;
    p2 <- -1;
    i <- 0;
    Mientras i<=3 Hacer
        j <- 0;
        Mientras j<=2 Hacer
            Si n[i][j] = nb Entonces
                r <- "SI EXISTE";
                p1 <- i;
                p2 <- j;
                Salir;
            FinSi
            j <- j + 1;
        FinMientras
        Si r = "SI EXISTE" Entonces
            Salir;
        FinSi
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Respuesta: ", r;
    Escribir "Posicion 1era Dim.: ", p1;
    Escribir "Posicion 2da Dim.: ", p2;
FinAlgoritmo
