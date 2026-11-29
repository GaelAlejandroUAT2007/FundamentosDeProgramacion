def main():
    c = ' '
    r = ""
    a = 0
    print("Caracter: ", end="")
    c = input().strip()[0]
    a = ord(c.upper())
    if a >= 48  and  a <= 57:
        r = "ES NUMERO"
    elif a >= 65  and  a <= 90:
        r = "ES LETRA"
    else:
        r = "ES SIMBOLO"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
