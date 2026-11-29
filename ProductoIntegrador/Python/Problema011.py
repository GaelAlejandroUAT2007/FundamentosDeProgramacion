def main():
    n1 = 0
    n2 = 0
    m = 0
    print("Numero 1: ", end="")
    n1 = int(input().strip())
    print("Numero 2: ", end="")
    n2 = int(input().strip())
    if n1 > n2:
        m = n1
    if n2 > n1:
        m = n2
    print()
    print("Mayor: " + str(m))

if __name__ == "__main__":
    main()
