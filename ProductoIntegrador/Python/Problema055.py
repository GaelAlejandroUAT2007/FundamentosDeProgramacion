def main():
    n = 0
    b = 0
    d = 0
    i = 0
    r = 0
    print("Numero Base 10: ", end="")
    n = int(input().strip())
    print("Convertir a base: ", end="")
    b = int(input().strip())
    while n > 0:
        d = n % b
        n //= b
        i = i * 10 + d
    while i > 0:
        d = i % 10
        i //= 10
        r = r * 10 + d
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
