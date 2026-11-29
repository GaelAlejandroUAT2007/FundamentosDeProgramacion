def main():
    l = ' '
    r = ""
    print("Letra: ", end="")
    l = input().strip()[0]
    l = l.upper()
    if l == 'A':
        r = "ES VOCAL"
    elif l == 'E':
        r = "ES VOCAL"
    elif l == 'I':
        r = "ES VOCAL"
    elif l == 'O':
        r = "ES VOCAL"
    elif l == 'U':
        r = "ES VOCAL"
    else:
        r = "NO ES VOCAL"
    print()
    print("Respuesta: " + str(r))

if __name__ == "__main__":
    main()
