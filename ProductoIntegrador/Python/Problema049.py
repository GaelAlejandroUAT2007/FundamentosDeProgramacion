def main():
    d = 0
    n = 0
    i = 0
    print("Numero: ", end="")
    n = int(input().strip())
    while n > 0:
        d = n % 10
        n = n // 10
        i = i * 10 + d
    print()
    print("Inverso: " + str(i))

if __name__ == "__main__":
    main()
