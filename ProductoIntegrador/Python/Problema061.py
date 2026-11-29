def main():
    i = 0
    n = 0
    c = 0
    print("Numero: ", end="")
    n = int(input().strip())
    i = 1
    while i<= n:
        c = c + (2 * i - 1)
        i += 1
    print()
    print("Cuadrado: " + str(c))

if __name__ == "__main__":
    main()
