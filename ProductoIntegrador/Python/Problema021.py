def main():
    t = 0
    c = ""
    print("Temperatura: ", end="")
    t = int(input().strip())
    if t < 10:
        c = "FRIO"
    else:
        if t >= 10  and  t <= 20:
            c = "NUBLADO"
        else:
            if t >= 21  and  t <= 30:
                c = "CALOR"
            else:
                c = "TROPICAL"
    print()
    print("Clima: " + str(c))

if __name__ == "__main__":
    main()
