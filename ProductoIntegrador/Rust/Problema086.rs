use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut nom: String = String::new();
    let mut can: i32 = 0;
    print!("Nombre: ");
    nom = leer();
    can = (nom.chars().count() as i32);
    println!();
    println!("Cantidad: {}", can);
}
