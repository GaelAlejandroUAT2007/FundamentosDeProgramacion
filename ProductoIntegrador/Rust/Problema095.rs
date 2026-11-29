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
    let mut f1: String = String::new();
    let mut f2: String = String::from("");
    let mut c: String = String::new();
    let mut i: i32 = 0;
    print!("Frase: ");
    f1 = leer_linea();
    i = 0;
    while i<=(f1.chars().count() as i32)-1 {
        c = f1.chars().skip((i) as usize).take((1) as usize).collect::<String>();
        if c == " " {
            c = String::from("*");
        }
        f2.push_str(&c);
        i += 1;
    }
    println!();
    println!("Frase encriptada: {}", f2);
}
