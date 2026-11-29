import math

def main():
    a = 0.0
    b = 0.0
    c = 0.0
    d = 0.0
    x1 = 0.0
    x2 = 0.0
    print("a: ", end="")
    a = float(input().strip())
    print("b: ", end="")
    b = float(input().strip())
    print("c: ", end="")
    c = float(input().strip())
    d = math.pow(b , 2.0) - 4.0 * a * c
    if a != 0  and  d >= 0:
        x1 = (-b + math.pow(d, (1.0 / 2.0))) / (2.0 * a)
        x2 = (-b - math.pow(d, (1.0 / 2.0))) / (2.0 * a)
    else:
        x1 = 0
        x2 = 0
    print()
    print("x1: " + str(x1))
    print("x2: " + str(x2))

if __name__ == "__main__":
    main()
