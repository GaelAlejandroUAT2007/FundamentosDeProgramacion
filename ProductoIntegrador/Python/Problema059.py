def main():
    i = 0
    n = 0
    c = 0
    print("Numero: ", end="")
    n = int(input().strip())
    i = 1
    while i<=n:
        c += 1
        i+=5
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
