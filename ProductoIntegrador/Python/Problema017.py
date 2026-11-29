def main():
    n = 0
    r = 0
    print("Numero: ", end="")
    n = int(input().strip())
    if  not (n % 2 == 0):
        r = n * 2
    else:
        r = n * 3
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
