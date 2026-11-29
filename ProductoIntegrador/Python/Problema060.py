def main():
    i = 0
    n = 0
    sp = 0
    si = 0
    print("Numero: ", end="")
    n = int(input().strip())
    i = 1
    while i <= n:
        si += i
        i += 2
    i = 2
    while i <= n:
        sp += i
        i += 2
    print()
    print("Suma pares: " + str(sp))
    print("Suma impares: " + str(si))

if __name__ == "__main__":
    main()
