def main():
    n1 = 0
    n2 = 0
    n3 = 0
    m = 0
    print("Numero 1: ", end="")
    n1 = int(input().strip())
    print("Numero 2: ", end="")
    n2 = int(input().strip())
    print("Numero 3: ", end="")
    n3 = int(input().strip())
    if n1 > n2:
        if n1 > n3:
            m = n1
        else:
            m = n3
    else:
        if n2 > n3:
            m = n2
        else:
            m = n3
    print()
    print("Mayor: " + str(m))

if __name__ == "__main__":
    main()
