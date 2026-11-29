def Ordenar(n):
    tmp = 0
    i = 0
    j = 0
    LI = 0
    LS = 0
    LI = 0
    LS = 3
    i = LI
    while i <= LS - 1:
        j = LI
        while j <= LS - 1:
            if n[j] > n[j + 1]:
                tmp = n[j]
                n[j] = n[j + 1]
                n[j + 1] = tmp
            j += 1
        i += 1

def main():
    n = [0] * 4
    print("Numero 1: ", end="")
    n[0] = int(input().strip())
    print("Numero 2: ", end="")
    n[1] = int(input().strip())
    print("Numero 3: ", end="")
    n[2] = int(input().strip())
    print("Numero 4: ", end="")
    n[3] = int(input().strip())
    Ordenar(n)
    print()
    print("Ordenado \n", end="")
    print("Numero 1: " + str(n[0]))
    print("Numero 2: " + str(n[1]))
    print("Numero 3: " + str(n[2]))
    print("Numero 4: " + str(n[3]))

if __name__ == "__main__":
    main()
