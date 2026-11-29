def Sumar(Num1, Num2):
    s = 0
    s = Num1 + Num2
    return s

def main():
    n1 = 0
    n2 = 0
    s = 0
    print("Numero 1: ", end="")
    n1 = int(input().strip())
    print("Numero 2: ", end="")
    n2 = int(input().strip())
    s = Sumar(n1, n2)
    print()
    print("Suma: " + str(s))

if __name__ == "__main__":
    main()
