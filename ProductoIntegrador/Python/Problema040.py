def main():
    n = 0
    u = 0
    d = 0
    c = 0
    m = 0
    r = ""
    print("Numero: ", end="")
    n = int(input().strip())
    if n <= 3999:
        u = n % 10
        n = n // 10
        d = n % 10
        n = n // 10
        c = n % 10
        n = n // 10
        m = n % 10
        if m == 1:
            r = "M"
        elif m == 2:
            r = "MM"
        elif m == 3:
            r = "MMM"
        if c == 1:
            r = r + "C"
        elif c == 2:
            r = r + "CC"
        elif c == 3:
            r = r + "CCC"
        elif c == 4:
            r = r + "CD"
        elif c == 5:
            r = r + "D"
        elif c == 6:
            r = r + "DC"
        elif c == 7:
            r = r + "DCC"
        elif c == 8:
            r = r + "DCCC"
        elif c == 9:
            r = r + "CM"
        if d == 1:
            r = r + "X"
        elif d == 2:
            r = r + "XX"
        elif d == 3:
            r = r + "XXX"
        elif d == 4:
            r = r + "XL"
        elif d == 5:
            r = r + "L"
        elif d == 6:
            r = r + "LX"
        elif d == 7:
            r = r + "LXX"
        elif d == 8:
            r = r + "LXXX"
        elif d == 9:
            r = r + "XC"
        if u == 1:
            r = r + "I"
        elif u == 2:
            r = r + "II"
        elif u == 3:
            r = r + "III"
        elif u == 4:
            r = r + "IV"
        elif u == 5:
            r = r + "V"
        elif u == 6:
            r = r + "VI"
        elif u == 7:
            r = r + "VII"
        elif u == 8:
            r = r + "VIII"
        elif u == 9:
            r = r + "IX"
    print()
    print("Romano: " + str(r))

if __name__ == "__main__":
    main()
