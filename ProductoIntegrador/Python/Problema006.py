def main():
    n = 0
    ni = 0
    r = 0
    print("Numero: ", end="")
    n = int(input().strip())
    r = n % 10
    n = n // 10
    ni = r * 10
    r = n % 10
    n = n // 10
    ni = (ni + r) * 10
    r = n % 10
    n = n // 10
    ni = (ni + r) * 10
    r = n % 10
    n = n // 10
    ni = (ni + r) * 10
    ni = ni + n
    print()
    print("Inverso: " + str(ni))

if __name__ == "__main__":
    main()
