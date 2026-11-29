def main():
    s0 = 0
    s1 = 0
    s2 = 0
    i = 0
    j = 0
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
    i = 0
    while i<=3:
        s0 += n[i][0]
        s1 += n[i][1]
        s2 += n[i][2]
        i += 1
    print()
    print("Suma Col. 0: " + str(s0))
    print("Suma Col. 1: " + str(s1))
    print("Suma Col. 2: " + str(s2))

if __name__ == "__main__":
    main()
