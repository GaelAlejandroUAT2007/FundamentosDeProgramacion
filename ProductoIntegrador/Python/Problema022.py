def main():
    DESC_G = 0.15
    DESC_A = 0.2
    REC_G = 0.1
    REC_A = 0.05
    mc = 0.0
    m = 0.0
    tp = 0.0
    tc = ' '
    fp = ' '
    r = ""
    print("Monto de compra: ", end="")
    mc = float(input().strip())
    print("Tipo de cliente: ", end="")
    tc = input().strip()[0]
    print("Forma de pago: ", end="")
    fp = input().strip()[0]
    if tc == 'G':
        if fp == 'C':
            m = mc * DESC_G
            tp = mc - m
            r = "DESCUENTO 15%"
        else:
            m = mc * REC_G
            tp = mc + m
            r = "RECARGO 10%"
    else:
        if fp == 'C':
            m = mc * DESC_A
            tp = mc - m
            r = "DESCUENTO 20%"
        else:
            m = mc * REC_A
            tp = mc + m
            r = "RECARGO 5%"
    print()
    print(str(r) + ": " + str(m))
    print("Total a pagar: " + str(tp))

if __name__ == "__main__":
    main()
