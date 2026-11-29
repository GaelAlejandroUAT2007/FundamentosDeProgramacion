def main():
    n = 0
    e = ""
    print("Numero: ", end="")
    n = int(input().strip())
    if n == 1:
        e = "VERANO"
    elif n == 2:
        e = "OTOÑO"
    elif n == 3:
        e = "INVIERNO"
    elif n == 4:
        e = "PRIMAVERA"
    print()
    print("Estacion: " + str(e))

if __name__ == "__main__":
    main()
