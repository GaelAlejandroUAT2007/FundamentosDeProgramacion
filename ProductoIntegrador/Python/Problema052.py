def main():
    n = 0
    i = 0
    d = 0
    t = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    t = n
    while t > 0:
        d = t % 10
        t = t // 10
        i = i * 10 + d
    if n == i:
        r = "ES CAPICUA"
    else:
        r = "NO ES CAPICUA"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
