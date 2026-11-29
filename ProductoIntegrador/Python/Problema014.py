def main():
    n = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    if n % 3 == 0  and  n % 5 == 0:
        r = "SI ES MULTIPLO DE 3 Y 5"
    else:
        r = "NO ES MULTIPLO DE 3 Y 5"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
