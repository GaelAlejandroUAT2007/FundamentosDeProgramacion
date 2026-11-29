def main():
    ni = 0
    nf = 0
    cp = 0
    cn = 0
    i = 0
    print("Num. Inicial: ", end="")
    ni = int(input().strip())
    print("Num. Final: ", end="")
    nf = int(input().strip())
    i = ni
    while i <= nf:
        if i != 0:
            if i < 0:
                cn += 1
            else:
                cp += 1
        i += 1
    print()
    print("Cant. Positivo: " + str(cp))
    print("Cant. Negativo: " + str(cn))

if __name__ == "__main__":
    main()
