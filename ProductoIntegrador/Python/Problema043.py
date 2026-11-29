def main():
    i = 0
    ni = 0
    nf = 0
    cp = 0
    print("Num. Inicial: ", end="")
    ni = int(input().strip())
    print("Num. Final: ", end="")
    nf = int(input().strip())
    i = ni + 1
    while i < nf:
        if i % 2 == 0:
            cp += 1
        i += 1
    print()
    print("Cant. Pares: " + str(cp))

if __name__ == "__main__":
    main()
