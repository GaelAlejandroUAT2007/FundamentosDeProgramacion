import math

def main():
    a = 0
    n = 0
    r = 0
    print("a: ", end="")
    a = int(input().strip())
    print("n: ", end="")
    n = int(input().strip())
    r = math.pow(a,(1.0/n))
    print()
    print("Radicacion: " + str(r))

if __name__ == "__main__":
    main()
