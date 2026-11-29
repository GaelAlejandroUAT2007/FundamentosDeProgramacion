def main():
    n1 = 0
    n2 = 0
    c = 0
    r = 0
    print("Numero 1: ", end="")
    n1 = int(input().strip())
    print("Numero 2: ", end="")
    n2 = int(input().strip())
    c = n1 // n2
    r = n1 % n2
    print()
    print("Cociente: " + str(c))
    print("Residuo: " + str(r))

if __name__ == "__main__":
    main()
