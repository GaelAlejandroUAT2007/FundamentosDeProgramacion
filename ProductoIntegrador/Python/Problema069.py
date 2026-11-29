def main():
    n = 0
    c = 0
    i = 0
    j = 0
    flag = False
    print("Numero: ", end="")
    n = int(input().strip())
    i = 2
    while i<=n:
        flag = True
        j = 2
        while j <= i // 2:
            if i % j == 0:
                flag = False
                break
            j  += 1
        if flag:
            c += 1
            flag = True
        i += 1
    print()
    print("Cantidad: " + str(c))

if __name__ == "__main__":
    main()
