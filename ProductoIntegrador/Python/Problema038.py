def main():
    d = 0
    m = 0
    a = 0
    dmax = 0
    r = ""
    print("Dia: ", end="")
    d = int(input().strip())
    print("Mes: ", end="")
    m = int(input().strip())
    print("Año: ", end="")
    a = int(input().strip())
    if m in (1, 3, 5, 7, 8, 10, 12):
        dmax = 31
    elif m in (4, 6, 9, 11):
        dmax = 30
    elif m == 2:
        if a % 4 == 0  and  ( not (a % 100 == 0)  or  a % 400 == 0):
            dmax = 29
        else:
            dmax = 28
    if (d > 0  and  d <= dmax)  and  (m > 0  and  m < 13)  and  a > 0:
        r = "CORRECTO"
    else:
        r = "INCORRECTO"
    print()
    print("Respuesta: " + str(r))

if __name__ == "__main__":
    main()
