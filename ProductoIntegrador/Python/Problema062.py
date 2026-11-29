def main():
    n = 0
    s = 0
    i = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    i = 1
    while i <= n // 2:
        if n % i == 0:
            s += i
        i += 1
    if n == s:
        r = "PERFECTO"
    else:
        r = "NO ES PERFECTO"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
