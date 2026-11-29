def ParImpar(num):
    r = ""
    if num % 2 == 0:
        r = "PAR"
    else:
        r = "IMPAR"
    return r

def main():
    n = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    r = ParImpar(n)
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
