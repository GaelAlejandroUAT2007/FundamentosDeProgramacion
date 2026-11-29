use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut a: i32 = 0;
    let mut n: i32 = 0;
    let mut p: i32 = 0;
    print!("a: ");
    a = leer().parse::<i32>().unwrap();
    print!("n: ");
    n = leer().parse::<i32>().unwrap();
    p = (a as f64).powf(n as f64) as i32;
    println!();
    println!("Potencia: {}", p);
}
