def main():
    d = 0
    i = 0
    c = 0
    n = [0] * 5
    print("Numero 1: ", end="")
    n[0] = int(input().strip())
    print("Numero 2: ", end="")
    n[1] = int(input().strip())
    print("Numero 3: ", end="")
    n[2] = int(input().strip())
    print("Numero 4: ", end="")
    n[3] = int(input().strip())
    print("Numero 5: ", end="")
    n[4] = int(input().strip())
    print("Divisor: ", end="")
    d = int(input().strip())
    i = 0
    while i <= 4:
        if n[i] % d == 0:
            c += 1
        i += 1
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
