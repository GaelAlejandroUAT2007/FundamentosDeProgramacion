import math

def main():
    PI = 3.14159
    a = 0.0
    r = 0.0
    print("Radio: ", end="")
    r = float(input().strip())
    a = PI * math.pow(r , 2)
    print()
    print("Area: " + str(a))

if __name__ == "__main__":
    main()
