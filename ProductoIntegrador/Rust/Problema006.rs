use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut ni: i32 = 0;
    let mut r: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    r = n % 10;
    n = n / 10;
    ni = r * 10;
    r = n % 10;
    n = n / 10;
    ni = (ni + r) * 10;
    r = n % 10;
    n = n / 10;
    ni = (ni + r) * 10;
    r = n % 10;
    n = n / 10;
    ni = (ni + r) * 10;
    ni = ni + n;
    println!();
    println!("Inverso: {}", ni);
}
