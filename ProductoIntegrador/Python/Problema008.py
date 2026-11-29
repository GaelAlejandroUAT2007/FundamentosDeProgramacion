import math

def main():
    c = 0.0
    r = 0.0
    t = 0.0
    i = 0.0
    m = 0.0
    print("Capital: ", end="")
    c = float(input().strip())
    print("Tasa de interes: ", end="")
    r = float(input().strip())
    print("Tiempo: ", end="")
    t = float(input().strip())
    m = math.pow((1 + r / 100), t) * c
    i = m - c
    print()
    print("Interes: " + str(i))
    print("Monto: " + str(m))

if __name__ == "__main__":
    main()
