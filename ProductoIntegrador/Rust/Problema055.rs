use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut b: i32 = 0;
    let mut d: i32 = 0;
    let mut i: i32 = 0;
    let mut r: i32 = 0;
    print!("Numero Base 10: ");
    n = leer().parse::<i32>().unwrap();
    print!("Convertir a base: ");
    b = leer().parse::<i32>().unwrap();
    while n > 0 {
        d = n % b;
        n /= b;
        i = i * 10 + d;
    }
    while i > 0 {
        d = i % 10;
        i /= 10;
        r = r * 10 + d;
    }
    println!();
    println!("Resultado: {}", r);
}
