def main():
    ni = 0
    nf = 0
    nm = 0
    c = 0
    i = 0
    print("Num. Inicial: ", end="")
    ni = int(input().strip())
    print("Num. Final: ", end="")
    nf = int(input().strip())
    print("Num. Multiplo: ", end="")
    nm = int(input().strip())
    i = ni
    while i<=nf:
        if i % nm == 0:
            c += 1
        i += 1
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
