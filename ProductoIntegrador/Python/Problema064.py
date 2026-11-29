def main():
    n = 0.0
    i = 0.0
    s = 0
    print("Numero: ", end="")
    n = float(input().strip())
    i = 1
    while i <= n - 1:
        s = s + (i / (i + 1))
        i += 1
    print()
    print("Suma: " + str(s))

if __name__ == "__main__":
    main()
