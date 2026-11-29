use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut d: i32 = 0;
    let mut i: i32 = 0;
    let mut r: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    print!("Divisor: ");
    d = leer().parse::<i32>().unwrap();
    i = n - 1;
    while i >= 1 {
        if i % d == 0 {
            r = i;
            break;
        }
        i-=1;
    }
    println!();
    println!("Respuesta: {}", r);
}
