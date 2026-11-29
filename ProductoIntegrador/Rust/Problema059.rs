use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut i: i32 = 0;
    let mut n: i32 = 0;
    let mut c: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    i = 1;
    while i<=n {
        c += 1;
        i+=5;
    }
    println!();
    println!("Cantidad: {}", c);
}
