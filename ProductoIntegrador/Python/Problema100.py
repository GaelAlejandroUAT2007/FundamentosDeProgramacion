def Factorial(num):
    i = 0
    f = 0
    f = 1
    i = 1
    while i<=num:
        f *= i
        i += 1
    return f

def main():
    n = 0
    f = 0
    print("Numero: ", end="")
    n = int(input().strip())
    f = Factorial(n)
    print()
    print("Factorial: " + str(f))

if __name__ == "__main__":
    main()
