import math

def main():
    a = 0
    n = 0
    p = 0
    print("a: ", end="")
    a = int(input().strip())
    print("n: ", end="")
    n = int(input().strip())
    p = int(math.pow(a,n))
    print()
    print("Potencia: " + str(p))

if __name__ == "__main__":
    main()
