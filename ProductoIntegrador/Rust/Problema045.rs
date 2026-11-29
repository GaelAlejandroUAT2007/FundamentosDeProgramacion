use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut c: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    while n > 0 {
        n = n / 10;
        c += 1;
    }
    println!();
    println!("Cant. Digitos: {}", c);
}
