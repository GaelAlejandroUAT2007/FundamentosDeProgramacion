use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut m: i32 = 0;
    let mut e: String = String::from("");
    print!("Mes: ");
    m = leer().parse::<i32>().unwrap();
    match m {
        1 | 2 | 3 => {
            e = String::from("VERANO");
        }
        4 | 5 | 6 => {
            e = String::from("OTOÑO");
        }
        7 | 8 | 9 => {
            e = String::from("INVIERNO");
        }
        10 | 11 | 12 => {
            e = String::from("PRIMAVERA");
        }
        _ => {}
    }
    println!();
    println!("Estacion: {}", e);
}
