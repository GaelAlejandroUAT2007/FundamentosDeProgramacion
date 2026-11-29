use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut l: char = ' ';
    let mut r: String = String::new();
    print!("Letra: ");
    l = leer().chars().next().unwrap();
    l = l.to_ascii_uppercase();
    if l == 'A' {
        r = String::from("ES VOCAL");
    }
    else if l == 'E' {
        r = String::from("ES VOCAL");
    }
    else if l == 'I' {
        r = String::from("ES VOCAL");
    }
    else if l == 'O' {
        r = String::from("ES VOCAL");
    }
    else if l == 'U' {
        r = String::from("ES VOCAL");
    }
    else {
        r = String::from("NO ES VOCAL");
    }
    println!();
    println!("Respuesta: {}", r);
}
