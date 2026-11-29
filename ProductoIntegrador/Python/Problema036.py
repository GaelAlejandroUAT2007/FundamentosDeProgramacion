def main():
    c = 0
    p = 0
    precio = 0
    print("Calidad: ", end="")
    c = int(input().strip())
    print("Producto: ", end="")
    p = int(input().strip())
    if c == 1:
        if p == 1:
            precio = 5000
        elif p == 2:
            precio = 4500
        elif p == 3:
            precio = 4000
    elif c == 2:
        if p == 1:
            precio = 4500
        elif p == 2:
            precio = 4000
        elif p == 3:
            precio = 3500
    elif c == 3:
        if p == 1:
            precio = 4000
        elif p == 2:
            precio = 3500
        elif p == 3:
            precio = 3000
    print()
    print("Precio: " + str(precio))

if __name__ == "__main__":
    main()
