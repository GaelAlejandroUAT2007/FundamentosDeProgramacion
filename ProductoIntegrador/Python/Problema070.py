def main():
    n = 0
    d = 0
    i = 0
    r = 0
    print("Numero: ", end="")
    n = int(input().strip())
    print("Divisor: ", end="")
    d = int(input().strip())
    i = n - 1
    while i >= 1:
        if i % d == 0:
            r = i
            break
        i-=1
    print()
    print("Respuesta: " + str(r))

if __name__ == "__main__":
    main()
