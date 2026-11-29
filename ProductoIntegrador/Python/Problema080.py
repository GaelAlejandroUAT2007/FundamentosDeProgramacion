def main():
    cp = 0
    ci = 0
    i = 0
    j = 0
    n = [[0] * 2 for _ in range(3)]
    print("Numero (0,0): ", end="")
    n[0][0] = int(input().strip())
    print("Numero (0,1): ", end="")
    n[0][1] = int(input().strip())
    print("Numero (1,0): ", end="")
    n[1][0] = int(input().strip())
    print("Numero (1,1): ", end="")
    n[1][1] = int(input().strip())
    print("Numero (2,0): ", end="")
    n[2][0] = int(input().strip())
    print("Numero (2,1): ", end="")
    n[2][1] = int(input().strip())
    i = 0
    while i<=2:
        j = 0
        while j<=1:
            if n[i][j] % 2 == 0:
                cp += 1
            else:
                ci += 1
            j += 1
        i += 1
    print()
    print("Cant. Pares: " + str(cp))
    print("Cant. Impares: " + str(ci))

if __name__ == "__main__":
    main()
