def main():
    nom = ""
    ape = ""
    nomape = ""
    print("Nombre: ", end="")
    nom = input().strip()
    print("Apellido: ", end="")
    ape = input().strip()
    nomape = nom + ", " + ape
    print()
    print("Nombre y Apellido: " + str(nomape))

if __name__ == "__main__":
    main()
