def main():
    a = 0.0
    b = 0.0
    x = 0.0
    print("a: ", end="")
    a = float(input().strip())
    print("b: ", end="")
    b = float(input().strip())
    if a != 0:
        x = -b / a
    else:
        x = 0
    print()
    print("x: " + str(x))

if __name__ == "__main__":
    main()
