def main():
    l = ' '
    r = ""
    print("Letra: ", end="")
    l = input().strip()[0]
    if l == 'a'  or  l == 'A':
        r = "ES VOCAL"
    elif l == 'e'  or  l == 'E':
        r = "ES VOCAL"
    elif l == 'i'  or  l == 'I':
        r = "ES VOCAL"
    elif l == 'o'  or  l == 'O':
        r = "ES VOCAL"
    elif l == 'u'  or  l == 'U':
        r = "ES VOCAL"
    else:
        r = "NO ES VOCAL"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
