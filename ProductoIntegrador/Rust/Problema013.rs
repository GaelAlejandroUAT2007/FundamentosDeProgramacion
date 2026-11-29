use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: char = ' ';
    let mut r: String = String::from("");
    print!("Caracter: ");
    c = leer().chars().next().unwrap();
    r = String::from("NO ES VOCAL");
    if c == 'a'  || c == 'A' {
        r = String::from("ES VOCAL");
    }
    if c == 'e' || c == 'E' {
        r = String::from("ES VOCAL");
    }
    if c == 'i' || c == 'I' {
        r = String::from("ES VOCAL");
    }
    if c == 'o' || c == 'O' {
        r = String::from("ES VOCAL");
    }
    if c == 'u' || c == 'U' {
        r = String::from("ES VOCAL");
    }
    println!();
    println!("Resultado: {}", r);
}
