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
    let mut r: i32 = 0;
    let mut op: char = ' ';
    print!("Operacion: ");
    op = leer().chars().next().unwrap();
    print!("Numero 1: ");
    n1 = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n2 = leer().parse::<i32>().unwrap();
    if op == '+' {
        r = n1 + n2;
    }
    else if op == '-' {
        r = n1 - n2;
    }
    else if op == '*' {
        r = n1 * n2;
    }
    else if op == '/' {
        if n2 != 0 {
            r = n1 / n2;
        }
        else {
            r = 0;
        }
    }
    println!();
    println!("Resultado: {}", r);
}
