use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: char = ' ';
    let mut n: char = ' ';
    let mut mp: i32 = 0;
    print!("Colegio: ");
    c = leer().chars().next().unwrap();
    print!("Nivel: ");
    n = leer().chars().next().unwrap();
    if c == 'N' {
        if n == 'A' {
            mp = 300;
        }
        else if n == 'B' {
            mp = 200;
        }
        else if n == 'C' {
            mp = 100;
        }
    }
    else if c == 'P' {
        if n == 'A' {
            mp = 400;
        }
        else if n == 'B' {
            mp = 300;
        }
        else if n == 'C' {
            mp = 200;
        }
    }
    println!();
    println!("Monto a pagar: {}", mp);
}
