def main():
    nb = 0
    p = 0
    i = 0
    r = ""
    n = [0] * 7
    print("Numero 1: ", end="")
    n[0] = int(input().strip())
    print("Numero 2: ", end="")
    n[1] = int(input().strip())
    print("Numero 3: ", end="")
    n[2] = int(input().strip())
    print("Numero 4: ", end="")
    n[3] = int(input().strip())
    print("Numero 5: ", end="")
    n[4] = int(input().strip())
    print("Numero 6: ", end="")
    n[5] = int(input().strip())
    print("Numero 7: ", end="")
    n[6] = int(input().strip())
    print("Numero a buscar: ", end="")
    nb = int(input().strip())
    r = "NO EXISTE"
    p = -1
    i = 0
    while i <=6:
        if n[i] == nb:
            r = "EXISTE"
            p = i
            break
        i += 1
    print()
    print("Respuesta: " + str(r))
    print("Posicion: " + str(p))

if __name__ == "__main__":
    main()
