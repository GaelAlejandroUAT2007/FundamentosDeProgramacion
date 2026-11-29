def main():
    n1 = 0
    n2 = 0
    r = 0
    op = ' '
    print("Operacion: ", end="")
    op = input().strip()[0]
    print("Numero 1: ", end="")
    n1 = int(input().strip())
    print("Numero 2: ", end="")
    n2 = int(input().strip())
    if op == '+':
        r = n1 + n2
    elif op == '-':
        r = n1 - n2
    elif op == '*':
        r = n1 * n2
    elif op == '//':
        if n2 != 0:
            r = n1 // n2
        else:
            r = 0
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
