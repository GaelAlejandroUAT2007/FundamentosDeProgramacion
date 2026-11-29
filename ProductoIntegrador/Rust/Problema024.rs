use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut a: f64 = 0.0;
    let mut b: f64 = 0.0;
    let mut c: f64 = 0.0;
    let mut d: f64 = 0.0;
    let mut x1: f64 = 0.0;
    let mut x2: f64 = 0.0;
    print!("a: ");
    a = leer().parse::<f64>().unwrap();
    print!("b: ");
    b = leer().parse::<f64>().unwrap();
    print!("c: ");
    c = leer().parse::<f64>().unwrap();
    d = (b  as f64).powf(2.0 as f64) - 4.0 * a * c;
    if a != 0.0 && d >= 0.0 {
        x1 = (-b + (d as f64).powf((1.0 / 2.0 as f64))) / (2.0 * a);
        x2 = (-b - (d as f64).powf((1.0 / 2.0 as f64))) / (2.0 * a);
    }
    else {
        x1 = 0.0;
        x2 = 0.0;
    }
    println!();
    println!("x1: {}", x1);
    println!("x2: {}", x2);
}
