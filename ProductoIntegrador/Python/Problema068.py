def main():
    n = 0
    i = 0
    flag = False
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    flag = True
    i = 2
    i = 2
    while i<=n//2:
        if n % i == 0:
            flag = False
            break
        i += 1
    if flag:
        r = "ES PRIMO"
    else:
        r = "NO ES PRIMO"
    print()
    print("Respuesta: " + str(r))

if __name__ == "__main__":
    main()
