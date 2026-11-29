use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: String = String::new();
    let mut r: String = String::new();
    let mut c: i32 = 0;
    print!("Nombre: ");
    n = leer();
    print!("Cantidad: ");
    c = leer().parse::<i32>().unwrap();
    r = n.chars().skip((0) as usize).take((c) as usize).collect::<String>();
    println!();
    println!("Respuesta: {}", r);
}
