SubProceso ParImpar(num, res Por Referencia)
    Definir r Como Cadena;
    r <- "";
    Si num  MOD  2 = 0 Entonces
        r <- "PAR";
    SiNo
        r <- "IMPAR";
    FinSi
    res <- r;
FinSubProceso

Algoritmo Problema098
    Definir n Como Entero;
    Definir r Como Cadena;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    ParImpar(n,r);
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
