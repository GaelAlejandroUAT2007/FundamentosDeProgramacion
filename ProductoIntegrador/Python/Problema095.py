def main():
    f1 = ""
    f2 = ""
    c = ""
    i = 0
    print("Frase: ", end="")
    f1 = input()
    i = 0
    while i<=len(f1)-1:
        c = f1[i:(i)+(1)]
        if c == " ":
            c = "*"
        f2 += c
        i += 1
    print()
    print("Frase encriptada: " + str(f2))

if __name__ == "__main__":
    main()
