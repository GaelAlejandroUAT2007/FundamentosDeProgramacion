def main():
    c = ' '
    n = ' '
    mp = 0
    print("Colegio: ", end="")
    c = input().strip()[0]
    print("Nivel: ", end="")
    n = input().strip()[0]
    if c == 'N':
        if n == 'A':
            mp = 300
        elif n == 'B':
            mp = 200
        elif n == 'C':
            mp = 100
    elif c == 'P':
        if n == 'A':
            mp = 400
        elif n == 'B':
            mp = 300
        elif n == 'C':
            mp = 200
    print()
    print("Monto a pagar: " + str(mp))

if __name__ == "__main__":
    main()
