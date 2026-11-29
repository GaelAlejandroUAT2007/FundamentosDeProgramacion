def CantidadDigitos(num):
    c = 0
    while num > 0:
        num = num // 10
        c += 1
    return c

def main():
    n = 0
    c = 0
    print("Numero: ", end="")
    n = int(input().strip())
    c = CantidadDigitos(n)
    print()
    print("Cant. Digitos: " + str(c))

if __name__ == "__main__":
    main()
