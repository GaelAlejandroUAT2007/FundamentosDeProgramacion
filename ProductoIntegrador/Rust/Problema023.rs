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
    let mut x: f64 = 0.0;
    print!("a: ");
    a = leer().parse::<f64>().unwrap();
    print!("b: ");
    b = leer().parse::<f64>().unwrap();
    if a != 0.0 {
        x = -b / a;
    }
    else {
        x = 0.0;
    }
    println!();
    println!("x: {}", x);
}
