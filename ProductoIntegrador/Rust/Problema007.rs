use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut s: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    s = (n * (n + 1)) / 2;
    println!();
    println!("Suma: {}", s);
}
