def main():
    d = 0
    m = 0
    n = 0
    print("Numero: ", end="")
    n = int(input().strip())
    while n > 0:
        d = n % 10
        if d > m:
            m = d
        n //= 10
    print()
    print("Digito mayor: " + str(m))

if __name__ == "__main__":
    main()
