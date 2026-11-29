use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn Sumar(Num1: i32, Num2: i32) -> i32 {
    let mut s: i32 = 0;
    s = Num1 + Num2;
    return s;
}

fn main() {
    let mut n1: i32 = 0;
    let mut n2: i32 = 0;
    let mut s: i32 = 0;
    print!("Numero 1: ");
    n1 = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n2 = leer().parse::<i32>().unwrap();
    s = Sumar(n1, n2);
    println!();
    println!("Suma: {}", s);
}
