def main():
    n = 0
    l = ""
    print("Numero: ", end="")
    n = int(input().strip())
    if n == 0:
        l = "CERO"
    elif n == 1:
        l = "UNO"
    elif n == 2:
        l = "DOS"
    elif n == 3:
        l = "TRES"
    elif n == 4:
        l = "CUATRO"
    elif n == 5:
        l = "CINCO"
    elif n == 6:
        l = "SEIS"
    elif n == 7:
        l = "SIETE"
    elif n == 8:
        l = "OCHO"
    elif n == 9:
        l = "NUEVE"
    print()
    print("Letra: " + str(l))

if __name__ == "__main__":
    main()
