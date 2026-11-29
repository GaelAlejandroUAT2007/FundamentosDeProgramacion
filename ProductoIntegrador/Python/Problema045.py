def main():
    n = 0
    c = 0
    print("Numero: ", end="")
    n = int(input().strip())
    while n > 0:
        n = n // 10
        c += 1
    print()
    print("Cant. Digitos: " + str(c))

if __name__ == "__main__":
    main()
