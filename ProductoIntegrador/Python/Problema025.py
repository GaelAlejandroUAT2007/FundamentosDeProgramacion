def main():
    h = 0
    m = 0
    s = 0
    print("Hora: ", end="")
    h = int(input().strip())
    print("Minuto: ", end="")
    m = int(input().strip())
    print("Segundo: ", end="")
    s = int(input().strip())
    s += 1
    if s == 60:
        s = 0
        m += 1
        if m == 60:
            m = 0
            h += 1
            if h == 24:
                h = 0
    print()
    print("Hora: " + str(h))
    print("Minuto: " + str(m))
    print("Segundo: " + str(s))

if __name__ == "__main__":
    main()
