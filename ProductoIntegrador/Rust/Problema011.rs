use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n1: i32 = 0;
    let mut n2: i32 = 0;
    let mut m: i32 = 0;
    print!("Numero 1: ");
    n1 = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n2 = leer().parse::<i32>().unwrap();
    if n1 > n2 {
        m = n1;
    }
    if n2 > n1 {
        m = n2;
    }
    println!();
    println!("Mayor: {}", m);
}
