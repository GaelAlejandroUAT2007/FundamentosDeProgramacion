use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut e: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    match n {
        1 => {
            e = String::from("VERANO");
        }
        2 => {
            e = String::from("OTOÑO");
        }
        3 => {
            e = String::from("INVIERNO");
        }
        4 => {
            e = String::from("PRIMAVERA");
        }
        _ => {}
    }
    println!();
    println!("Estacion: {}", e);
}
