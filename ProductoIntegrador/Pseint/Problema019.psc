Algoritmo Problema019
    Definir D1 Como Real;
    D1 <- 0.1;
    Definir D2 Como Real;
    D2 <- 0.2;
    Definir IGV Como Real;
    IGV <- 0.19;
    Definir c, m_d, m_igv, p Como Real;
    Escribir Sin Saltar "Consumo: ";
    Leer c;
    Si c <= 100 Entonces
        m_d <- c * D1;
    SiNo
        m_d <- c * D2;
    FinSi
    m_igv <- (c - m_d) * IGV;
    p <- c - m_d + m_igv;
    Escribir "";
    Escribir "Monto descuento: ", m_d;
    Escribir "Impuesto IGV: ", m_igv;
    Escribir "Importe a pagar: ", p;
FinAlgoritmo
