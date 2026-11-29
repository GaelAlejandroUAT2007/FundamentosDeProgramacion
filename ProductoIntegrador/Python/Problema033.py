def main():
    p = 0
    f = ""
    print("Puntaje: ", end="")
    p = int(input().strip())
    if p >= 70  and  p <= 79:
        f = "CIENCIAS"
    elif p >= 80  and  p <= 89:
        f = "INDUSTRIAL"
    elif p >= 90  and  p <= 99:
        f = "ELECTRONICA"
    elif p >= 100:
        f = "SISTEMAS"
    else:
        f = "NINGUNA"
    print()
    print("Facultad: " + str(f))

if __name__ == "__main__":
    main()
