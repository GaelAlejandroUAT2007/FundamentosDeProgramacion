def main():
    tmp = 0
    i = 0
    j = 0
    x = 0
    LS = 0
    n = [[0] * 3 for _ in range(3)]
    o = [0] * 9
    print("Numero (0,0): ", end="")
    n[0][0] = int(input().strip())
    print("Numero (0,1): ", end="")
    n[0][1] = int(input().strip())
    print("Numero (0,2): ", end="")
    n[0][2] = int(input().strip())
    print("Numero (1,0): ", end="")
    n[1][0] = int(input().strip())
    print("Numero (1,1): ", end="")
    n[1][1] = int(input().strip())
    print("Numero (1,2): ", end="")
    n[1][2] = int(input().strip())
    print("Numero (2,0): ", end="")
    n[2][0] = int(input().strip())
    print("Numero (2,1): ", end="")
    n[2][1] = int(input().strip())
    print("Numero (2,2): ", end="")
    n[2][2] = int(input().strip())
    x = 0
    i = 0
    while i<=2:
        j = 0
        while j<=2:
            o[x] = n[i][j]
            x += 1
            j += 1
        i += 1
    LS = len(o) - 1
    i = 0
    while i<=LS - 1:
        j = 0
        while j <= LS - 1:
            if o[j] > o[j + 1]:
                tmp = o[j + 1]
                o[j + 1] = o[j]
                o[j] = tmp
            j += 1
        i += 1
    x = 0
    i = 0
    while i<=2:
        j = 0
        while j<=2:
            n[i][j] = o[x]
            x += 1
            j += 1
        i += 1
    print()
    print("Ordenado\n", end="")
    print("Numero (0,0): " + str(n[0][0]))
    print("Numero (0,1): " + str(n[0][1]))
    print("Numero (0,2): " + str(n[0][2]))
    print("Numero (1,0): " + str(n[1][0]))
    print("Numero (1,1): " + str(n[1][1]))
    print("Numero (1,2): " + str(n[1][2]))
    print("Numero (2,0): " + str(n[2][0]))
    print("Numero (2,1): " + str(n[2][1]))
    print("Numero (2,2): " + str(n[2][2]))

if __name__ == "__main__":
    main()
