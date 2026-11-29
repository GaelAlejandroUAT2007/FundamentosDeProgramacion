def main():
    i = 0
    ni = 0
    nf = 0
    c = 0
    print("Num. Inicial: ", end="")
    ni = int(input().strip())
    print("Num. Final: ", end="")
    nf = int(input().strip())
    ni = ni + 1
    nf = nf - 1
    i = ni
    while i<=nf:
        c += 1
        i += 1
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
