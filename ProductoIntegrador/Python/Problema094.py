def main():
    f1 = ""
    f2 = ""
    t = ""
    i = 0
    p = 0
    print("Frase: ", end="")
    f1 = input()
    p = 0
    i = 0
    while i<len(f1):
        if f1[i:(i)+(1)] == " ":
            t = f1[p:(p)+(i-p)]
            p = i + 1
            f2 = f2 + t
        i += 1
    t = f1[p:(p)+(i-p)]
    f2 = f2 + t
    print()
    print("Frase sin espacios: " + str(f2))

if __name__ == "__main__":
    main()
