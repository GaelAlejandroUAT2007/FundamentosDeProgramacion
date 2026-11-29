use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut p: String = String::new();
    let mut t: String = String::new();
    let mut u: String = String::new();
    let mut n: String = String::new();
    let mut c: String = String::new();
    let mut l = String::new();
    print!("Nombre: ");
    n = leer();
    p = n.chars().skip((0) as usize).take((1) as usize).collect::<String>();
    t = n.chars().skip((2) as usize).take((1) as usize).collect::<String>();
    u = n.chars().skip(((n.chars().count() as i32)-1) as usize).take((1) as usize).collect::<String>();
    l = ((n.chars().count() as i32)).to_string();
    format!("{}{}{}{}", p, t, u, l);
    println!();
    println!("Codigo: {}", c);
}
