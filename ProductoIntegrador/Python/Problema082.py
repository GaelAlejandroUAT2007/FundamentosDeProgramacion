def main():
    i = 0
    j = 0
    a = [[0] * 2 for _ in range(2)]
    b = [[0] * 2 for _ in range(2)]
    c = [[0] * 2 for _ in range(2)]
    print("Arreglos A: \n", end="")
    print("=========== \n", end="")
    print("Numero (0,0): ", end="")
    a[0][0] = int(input().strip())
    print("Numero (0,1): ", end="")
    a[0][1] = int(input().strip())
    print("Numero (1,0): ", end="")
    a[1][0] = int(input().strip())
    print("Numero (1,1): ", end="")
    a[1][1] = int(input().strip())
    print()
    print("Arreglos B: \n", end="")
    print("=========== \n", end="")
    print("Numero (0,0): ", end="")
    b[0][0] = int(input().strip())
    print("Numero (0,1): ", end="")
    b[0][1] = int(input().strip())
    print("Numero (1,0): ", end="")
    b[1][0] = int(input().strip())
    print("Numero (1,1): ", end="")
    b[1][1] = int(input().strip())
    i = 0
    while i<=1:
        j = 0
        while j<=1:
            c[i][j] = a[i][j] + b[i][j]
            j += 1
        i += 1
    print("Arreglos C: \n", end="")
    print("=========== \n", end="")
    print("Numero (0,0): " + str(c[0][0]))
    print("Numero (0,1): " + str(c[0][1]))
    print("Numero (1,0): " + str(c[1][0]))
    print("Numero (1,1): " + str(c[1][1]))

if __name__ == "__main__":
    main()
