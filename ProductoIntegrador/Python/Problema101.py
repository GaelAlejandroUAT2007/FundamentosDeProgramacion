def Sumar(num):
    s = 0
    i = 0
    i = 0
    while i <= 4:
        s += num[i]
        i += 1
    return s

def main():
    s = 0
    n = [0] * 5
    print("Numero 1: ", end="")
    n[0] = int(input().strip())
    print("Numero 2: ", end="")
    n[1] = int(input().strip())
    print("Numero 3: ", end="")
    n[2] = int(input().strip())
    print("Numero 4: ", end="")
    n[3] = int(input().strip())
    print("Numero 5: ", end="")
    n[4] = int(input().strip())
    s = Sumar(n)
    print()
    print("Suma: " + str(s))

if __name__ == "__main__":
    main()
