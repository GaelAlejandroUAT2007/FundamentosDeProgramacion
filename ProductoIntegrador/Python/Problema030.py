def main():
    m = 0
    e = ""
    print("Mes: ", end="")
    m = int(input().strip())
    if m in (1, 2, 3):
        e = "VERANO"
    elif m in (4, 5, 6):
        e = "OTOÑO"
    elif m in (7, 8, 9):
        e = "INVIERNO"
    elif m in (10, 11, 12):
        e = "PRIMAVERA"
    print()
    print("Estacion: " + str(e))

if __name__ == "__main__":
    main()
