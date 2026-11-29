use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut d: i32 = 0;
    let mut c: i32 = 0;
    let mut r: i32 = 0;
    print!("Numerador: ");
    n = leer().parse::<i32>().unwrap();
    print!("Denominador: ");
    d = leer().parse::<i32>().unwrap();
    while n >= d {
        n -= d;
        c += 1;
    }
    r = n;
    println!();
    println!("Cociente: {}", c);
    println!("Residuo: {}", r);
}
