use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut l: char = ' ';
    let mut r: String = String::from("");
    print!("Letra: ");
    l = leer().chars().next().unwrap();
    if l == 'a' || l == 'A' {
        r = String::from("ES VOCAL");
    }
    else if l == 'e' || l == 'E' {
        r = String::from("ES VOCAL");
    }
    else if l == 'i' || l == 'I' {
        r = String::from("ES VOCAL");
    }
    else if l == 'o' || l == 'O' {
        r = String::from("ES VOCAL");
    }
    else if l == 'u' || l == 'U' {
        r = String::from("ES VOCAL");
    }
    else {
        r = String::from("NO ES VOCAL");
    }
    println!();
    println!("Resultado: {}", r);
}
