def main():
    n = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    if n % 2 == 0:
        r = "PAR"
    else:
        r = "IMPAR"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
