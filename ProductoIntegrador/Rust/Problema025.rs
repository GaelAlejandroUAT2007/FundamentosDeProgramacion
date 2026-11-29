use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut h: i32 = 0;
    let mut m: i32 = 0;
    let mut s: i32 = 0;
    print!("Hora: ");
    h = leer().parse::<i32>().unwrap();
    print!("Minuto: ");
    m = leer().parse::<i32>().unwrap();
    print!("Segundo: ");
    s = leer().parse::<i32>().unwrap();
    s += 1;
    if s == 60 {
        s = 0;
        m += 1;
        if m == 60 {
            m = 0;
            h += 1;
            if h == 24 {
                h = 0;
            }
        }
    }
    println!();
    println!("Hora: {}", h);
    println!("Minuto: {}", m);
    println!("Segundo: {}", s);
}
