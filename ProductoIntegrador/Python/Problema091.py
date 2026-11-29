def main():
    n = ""
    r = ""
    c = 0
    print("Nombre: ", end="")
    n = input().strip()
    print("Cantidad: ", end="")
    c = int(input().strip())
    r = n[0:(0)+(c)]
    print()
    print("Respuesta: " + str(r))

if __name__ == "__main__":
    main()
