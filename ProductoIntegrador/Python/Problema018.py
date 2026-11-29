def main():
    n1 = 0
    n2 = 0
    n3 = 0
    mayor = 0
    inter = 0
    menor = 0
    print("Numero 1: ", end="")
    n1 = int(input().strip())
    print("Numero 2: ", end="")
    n2 = int(input().strip())
    print("Numero 3: ", end="")
    n3 = int(input().strip())
    if n1 > n2  and  n1 > n3:
        mayor = n1
    else:
        if n2 > n1  and  n2 > n3:
            mayor = n2
        else:
            mayor = n3
    if n1 < n2  and  n1 < n3:
        menor = n1
    else:
        if n2 < n1  and  n2 < n3:
            menor = n2
        else:
            menor = n3
    inter = (n1 + n2 + n3) - (mayor + menor)
    print()
    print("Mayor: " + str(mayor))
    print("Intermedio: " + str(inter))
    print("Menor : " + str(menor))

if __name__ == "__main__":
    main()
