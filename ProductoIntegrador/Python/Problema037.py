def main():
    d1 = 0
    d2 = 0
    d3 = 0
    p = ""
    print("Dado 1: ", end="")
    d1 = int(input().strip())
    print("Dado 2: ", end="")
    d2 = int(input().strip())
    print("Dado 3: ", end="")
    d3 = int(input().strip())
    if d1 == 6  and  d2 == 6  and  d3 == 6:
        p = "ORO"
    elif d1 == 6  and  d2 == 6  or  d1 == 6  and  d3 == 6  or  d2 == 6  and  d3 == 6:
        p = "PLATA"
    elif d1 == 6  or  d2 == 6  or  d3 == 6:
        p = "BRONCE"
    else:
        p = "PERDIO"
    print()
    print("Premio: " + str(p))

if __name__ == "__main__":
    main()
