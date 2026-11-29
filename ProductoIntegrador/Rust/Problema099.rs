use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn CantidadDigitos(mut num: i32) -> i32 {
    let mut c: i32 = 0;
    while num > 0 {
        num = num / 10;
        c += 1;
    }
    return c;
}

fn main() {
    let mut n: i32 = 0;
    let mut c: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    c = CantidadDigitos(n);
    println!();
    println!("Cant. Digitos: {}", c);
}
