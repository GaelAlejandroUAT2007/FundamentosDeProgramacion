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
    let mut t: String = String::new();
    let mut i: i32 = 0;
    let mut p: i32 = 0;
    print!("Frase: ");
    f1 = leer_linea();
    p = 0;
    i = 0;
    while i<(f1.chars().count() as i32) {
        if f1.chars().skip((i) as usize).take((1) as usize).collect::<String>() == " " {
            t = f1.chars().skip((p) as usize).take((i-p) as usize).collect::<String>();
            p = i + 1;
            f2.push_str(&t);
        }
        i += 1;
    }
    t = f1.chars().skip((p) as usize).take((i-p) as usize).collect::<String>();
    f2.push_str(&t);
    println!();
    println!("Frase sin espacios: {}", f2);
}
