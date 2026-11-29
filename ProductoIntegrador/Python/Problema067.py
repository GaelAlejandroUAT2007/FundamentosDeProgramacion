def main():
    n = 0
    f = 0
    i = 0
    print("Numero: ", end="")
    n = int(input().strip())
    f = 1
    i = 1
    while i<=n:
        f *= i
        i += 1
    print()
    print("Factorial: " + str(f))

if __name__ == "__main__":
    main()
