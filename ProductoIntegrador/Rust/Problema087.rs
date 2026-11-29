use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut nom: String = String::new();
    let mut ape: String = String::new();
    let mut nomape: String = String::new();
    print!("Nombre: ");
    nom = leer();
    print!("Apellido: ");
    ape = leer();
    format!("{}, {}", nom, ape);
    println!();
    println!("Nombre y Apellido: {}", nomape);
}
