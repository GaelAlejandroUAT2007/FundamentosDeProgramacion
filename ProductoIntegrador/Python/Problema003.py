def main():
    vv = 0.0
    igv = 0.0
    pv = 0.0
    print("Valor de venta: ", end="")
    vv = float(input().strip())
    igv = vv * 0.19
    pv = vv + igv
    print()
    print("IGV: " + str(igv))
    print("precio de venta: " + str(pv))

if __name__ == "__main__":
    main()
