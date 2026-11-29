def main():
    n = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    if n > 0:
        r = "POSITIVO"
    if n < 0:
        r = "NEGATIVO"
    if n == 0:
        r = "NEUTRO"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
