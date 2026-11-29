use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut d: i32 = 0;
    let mut m: i32 = 0;
    let mut n: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    while n > 0 {
        d = n % 10;
        if d > m {
            m = d;
        }
        n /= 10;
    }
    println!();
    println!("Digito mayor: {}", m);
}
