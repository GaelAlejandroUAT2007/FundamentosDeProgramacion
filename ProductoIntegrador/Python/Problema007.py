def main():
    n = 0
    s = 0
    print("Numero: ", end="")
    n = int(input().strip())
    s = (n * (n + 1)) // 2
    print()
    print("Suma: " + str(s))

if __name__ == "__main__":
    main()
