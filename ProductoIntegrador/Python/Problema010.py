def main():
    HORA = 3600
    MINUTO = 60
    t = 0
    h = 0
    m = 0
    s = 0
    print("Tiempo en segundos: ", end="")
    t = int(input().strip())
    h = t // HORA
    t = t % HORA
    m = t // MINUTO
    s = t % MINUTO
    print()
    print("Hora: " + str(h))
    print("Minuto: " + str(m))
    print("Segundo: " + str(s))

if __name__ == "__main__":
    main()
