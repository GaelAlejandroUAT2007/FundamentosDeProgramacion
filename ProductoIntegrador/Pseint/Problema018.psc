Algoritmo Problema018
    Definir n1, n2, n3, mayor, inter, menor Como Entero;
    Escribir Sin Saltar "Numero 1: ";
    Leer n1;
    Escribir Sin Saltar "Numero 2: ";
    Leer n2;
    Escribir Sin Saltar "Numero 3: ";
    Leer n3;
    Si n1 > n2  Y  n1 > n3 Entonces
        mayor <- n1;
    SiNo
        Si n2 > n1  Y  n2 > n3 Entonces
            mayor <- n2;
        SiNo
            mayor <- n3;
        FinSi
    FinSi
    Si n1 < n2  Y  n1 < n3 Entonces
        menor <- n1;
    SiNo
        Si n2 < n1  Y  n2 < n3 Entonces
            menor <- n2;
        SiNo
            menor <- n3;
        FinSi
    FinSi
    inter <- (n1 + n2 + n3) - (mayor + menor);
    Escribir "";
    Escribir "Mayor: ", mayor;
    Escribir "Intermedio: ", inter;
    Escribir "Menor : ", menor;
FinAlgoritmo
