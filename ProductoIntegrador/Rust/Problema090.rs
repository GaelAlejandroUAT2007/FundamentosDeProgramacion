use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: char = ' ';
    let mut r: String = String::new();
    let mut a: i32 = 0;
    print!("Caracter: ");
    c = leer().chars().next().unwrap();
    a = (c.to_ascii_uppercase() as u8 as i32);
    if a >= 48 && a <= 57 {
        r = String::from("ES NUMERO");
    }
    else if a >= 65 && a <= 90 {
        r = String::from("ES LETRA");
    }
    else {
        r = String::from("ES SIMBOLO");
    }
    println!();
    println!("Resultado: {}", r);
}
