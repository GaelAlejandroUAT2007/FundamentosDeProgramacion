def main():
    m = 0
    a = 0
    d = 0
    ml = ""
    print("Mes: ", end="")
    m = int(input().strip())
    print("Año: ", end="")
    a = int(input().strip())
    if m == 1:
        d = 31
        ml = "ENERO"
    elif m == 2:
        if a % 4 == 0  and  (a % 100 != 0  or  a % 400 == 0):
            d = 29
        else:
            d = 28
        ml = "FEBRERO"
    elif m == 3:
        d = 31
        ml = "MARZO"
    elif m == 4:
        d = 30
        ml = "ABRIL"
    elif m == 5:
        d = 31
        ml = "MAYO"
    elif m == 6:
        d = 30
        ml = "JUNIO"
    elif m == 7:
        d = 31
        ml = "JULIO"
    elif m == 8:
        d = 31
        ml = "AGOSTO"
    elif m == 9:
        d = 30
        ml = "SEPTIEMBRE"
    elif m == 10:
        d = 31
        ml = "OCTUBRE"
    elif m == 11:
        d = 30
        ml = "NOVIEMBRE"
    elif m == 12:
        d = 31
        ml = "DICIEMBRE"
    print()
    print("Mes: " + str(ml))
    print("Dias: " + str(d))

if __name__ == "__main__":
    main()
