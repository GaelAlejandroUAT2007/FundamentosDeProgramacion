def main():
    p = ""
    t = ""
    u = ""
    n = ""
    c = ""
    l = ""
    print("Nombre: ", end="")
    n = input().strip()
    p = n[0:(0)+(1)]
    t = n[2:(2)+(1)]
    u = n[len(n)-1:(len(n)-1)+(1)]
    l = str(len(n))
    c = p + t + u + l
    print()
    print("Codigo: " + str(c))

if __name__ == "__main__":
    main()
