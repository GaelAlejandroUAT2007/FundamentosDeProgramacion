use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn leer_linea() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim_end_matches(&['\r', '\n'][..]).to_string()
}

fn main() {
    let mut f: String = String::new();
    let mut l: String = String::new();
    let mut c: i32 = 0;
    let mut i: i32 = 0;
    print!("Frase: ");
    f = leer_linea();
    print!("Letra: ");
    l = leer();
    i = 0;
    while i<=(f.chars().count() as i32)-1 {
        if f.chars().nth((i) as usize).unwrap().to_ascii_uppercase()==l.chars().nth((0) as usize).unwrap().to_ascii_uppercase() {
            c += 1;
        }
        i += 1;
    }
    println!();
    println!("Cantidad: {}", c);
}
