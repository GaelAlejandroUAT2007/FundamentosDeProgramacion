use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: char = ' ';
    let mut a: i32 = 0;
    print!("Caracter: ");
    c = leer().chars().next().unwrap();
    a = (c as u8 as i32);
    println!();
    println!("ASCII: {}", a);
}
