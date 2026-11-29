def main():
    i = 0
    n = 0
    s = 0
    print("Numero: ", end="")
    n = int(input().strip())
    i = 1
    while i <= n:
        s = s + i
        i = i + 1
    print()
    print("Suma: " + str(s))

if __name__ == "__main__":
    main()
