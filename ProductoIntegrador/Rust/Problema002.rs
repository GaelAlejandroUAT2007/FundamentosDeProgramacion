use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n1: i32 = 0;
    let mut n2: i32 = 0;
    let mut c: i32 = 0;
    let mut r: i32 = 0;
    print!("Numero 1: ");
    n1 = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n2 = leer().parse::<i32>().unwrap();
    c = n1 / n2;
    r = n1 % n2;
    println!();
    println!("Cociente: {}", c);
    println!("Residuo: {}", r);
}
