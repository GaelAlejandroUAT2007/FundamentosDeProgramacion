def main():
    c = ' '
    r = ""
    print("Caracter: ", end="")
    c = input().strip()[0]
    r = "NO ES VOCAL"
    if c == 'a'   or  c == 'A':
        r = "ES VOCAL"
    if c == 'e'  or  c == 'E':
        r = "ES VOCAL"
    if c == 'i'  or  c == 'I':
        r = "ES VOCAL"
    if c == 'o'  or  c == 'O':
        r = "ES VOCAL"
    if c == 'u'  or  c == 'U':
        r = "ES VOCAL"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
