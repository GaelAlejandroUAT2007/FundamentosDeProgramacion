def main():
    c = 0
    i = 0
    j = 0
    a = [0] * 4
    b = [0] * 4
    print("Arreglo A  \n", end="")
    print("========== \n", end="")
    print("Numero 1: ", end="")
    a[0] = int(input().strip())
    print("Numero 2: ", end="")
    a[1] = int(input().strip())
    print("Numero 3: ", end="")
    a[2] = int(input().strip())
    print("Numero 4: ", end="")
    a[3] = int(input().strip())
    print()
    print("Arreglo B  \n", end="")
    print("========== \n", end="")
    print("Numero 1: ", end="")
    b[0] = int(input().strip())
    print("Numero 2: ", end="")
    b[1] = int(input().strip())
    print("Numero 3: ", end="")
    b[2] = int(input().strip())
    print("Numero 4: ", end="")
    b[3] = int(input().strip())
    i = 0
    while i <=3:
        j = 0
        while j <=3:
            if a[i] == b[j]:
                c += 1
            j += 1
        i += 1
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
