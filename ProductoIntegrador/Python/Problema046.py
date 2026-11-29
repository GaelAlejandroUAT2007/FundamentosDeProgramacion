def main():
    i = 0
    d = 0
    c = 0
    n = 0
    print("Numero: ", end="")
    n = int(input().strip())
    while n > 0:
        d = n % 10
        if d % 2 == 0:
            c += 1
        n //= 10
    print()
    print("Cant. Digito pares: " + str(c))

if __name__ == "__main__":
    main()
