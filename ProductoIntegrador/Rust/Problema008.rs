use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: f64 = 0.0;
    let mut r: f64 = 0.0;
    let mut t: f64 = 0.0;
    let mut i: f64 = 0.0;
    let mut m: f64 = 0.0;
    print!("Capital: ");
    c = leer().parse::<f64>().unwrap();
    print!("Tasa de interes: ");
    r = leer().parse::<f64>().unwrap();
    print!("Tiempo: ");
    t = leer().parse::<f64>().unwrap();
    m = ((1.0 + r / 100.0) as f64).powf(t as f64) * c;
    i = m - c;
    println!();
    println!("Interes: {}", i);
    println!("Monto: {}", m);
}
