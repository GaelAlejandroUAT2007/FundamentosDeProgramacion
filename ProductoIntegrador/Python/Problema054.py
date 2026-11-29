def main():
    n = 0
    b = 0
    d = 0
    flag = False
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    print("Base: ", end="")
    b = int(input().strip())
    flag = True
    while n > 0:
        d = n % 10
        n //= 10
        if d >= b:
            flag = False
            break
    if flag:
        r = "BASE CORRECTA"
    else:
        r = "BASE INCORRECTA"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
