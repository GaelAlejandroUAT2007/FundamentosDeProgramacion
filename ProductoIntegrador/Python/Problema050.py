import math

def main():
    t = 0
    d = 0
    s = 0
    n = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    t = n
    while t > 0:
        d = t % 10
        t //= 10
        s = (int)(s + math.pow(d, 3.0))
    if n == s:
        r = "CUBO PERFECTO"
    else:
        r = "NO ES CUBO PERFECTO"
    print()
    print("Resultado: " + str(r))

if __name__ == "__main__":
    main()
