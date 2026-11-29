def main():
    n = 0
    d = 0
    c = 0
    r = 0
    print("Numerador: ", end="")
    n = int(input().strip())
    print("Denominador: ", end="")
    d = int(input().strip())
    while n >= d:
        n -= d
        c += 1
    r = n
    print()
    print("Cociente: " + str(c))
    print("Residuo: " + str(r))

if __name__ == "__main__":
    main()
