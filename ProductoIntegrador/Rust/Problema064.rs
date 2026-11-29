use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: f64 = 0.0;
    let mut i: f64 = 0.0;
    let mut s: f64 = 0.0;
    print!("Numero: ");
    n = leer().parse::<f64>().unwrap();
    i = 1.0;
    while i <= n - 1.0 {
        s = s + (i / (i + 1.0));
        i += 1.0;
    }
    println!();
    println!("Suma: {}", s);
}
