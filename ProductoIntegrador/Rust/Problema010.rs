use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let HORA: i32 = 3600;
    let MINUTO: i32 = 60;
    let mut t: i32 = 0;
    let mut h: i32 = 0;
    let mut m: i32 = 0;
    let mut s: i32 = 0;
    print!("Tiempo en segundos: ");
    t = leer().parse::<i32>().unwrap();
    h = t / HORA;
    t = t % HORA;
    m = t / MINUTO;
    s = t % MINUTO;
    println!();
    println!("Hora: {}", h);
    println!("Minuto: {}", m);
    println!("Segundo: {}", s);
}
