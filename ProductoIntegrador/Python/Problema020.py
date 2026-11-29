def main():
    D1 = 0.1
    D2 = 0.2
    D3 = 0.3
    IGV = 0.19
    c = 0.0
    m_d = 0.0
    m_igv = 0.0
    p = 0.0
    print("Consumo: ", end="")
    c = float(input().strip())
    if c > 200:
        m_d = c * D3
    else:
        if c > 100:
            m_d = c * D2
        else:
            m_d = c * D1
    m_igv = (c - m_d) * IGV
    p = c - m_d + m_igv
    print()
    print("Monto descuento: " + str(m_d))
    print("Impuesto IGV: " + str(m_igv))
    print("Importe a pagar: " + str(p))

if __name__ == "__main__":
    main()
