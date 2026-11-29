def main():
    nb = 0
    i = 0
    j = 0
    p1 = 0
    p2 = 0
    r = ""
    n = [[0] * 3 for _ in range(4)]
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
    print("Numero (3,0): ", end="")
    n[3][0] = int(input().strip())
    print("Numero (3,1): ", end="")
    n[3][1] = int(input().strip())
    print("Numero (3,2): ", end="")
    n[3][2] = int(input().strip())
    print("Numero a buscar: ", end="")
    nb = int(input().strip())
    r = "NO EXISTE"
    p1 = -1
    p2 = -1
    i = 0
    while i<=3:
        j = 0
        while j<=2:
            if n[i][j] == nb:
                r = "SI EXISTE"
                p1 = i
                p2 = j
                break
            j += 1
        if r == "SI EXISTE":
            break
        i += 1
    print()
    print("Respuesta: " + str(r))
    print("Posicion 1era Dim.: " + str(p1))
    print("Posicion 2da Dim.: " + str(p2))

if __name__ == "__main__":
    main()
