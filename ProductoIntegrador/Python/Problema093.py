def main():
    f = ""
    l = ""
    c = 0
    i = 0
    print("Frase: ", end="")
    f = input()
    print("Letra: ", end="")
    l = input().strip()
    i = 0
    while i<=len(f)-1:
        if f[i].upper()==l[0].upper():
            c += 1
        i += 1
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
