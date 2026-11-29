use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let PI: f64 = 3.14159;
    let mut a: f64 = 0.0;
    let mut r: f64 = 0.0;
    print!("Radio: ");
    r = leer().parse::<f64>().unwrap();
    a = PI * (r  as f64).powf(2 as f64);
    println!();
    println!("Area: {}", a);
}
