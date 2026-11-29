use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut d: i32 = 0;
    let mut m: i32 = 0;
    let mut e: String = String::from("");
    print!("Dia: ");
    d = leer().parse::<i32>().unwrap();
    print!("Mes: ");
    m = leer().parse::<i32>().unwrap();
    match m {
        1 | 2 | 3 => {
            e = String::from("VERANO");
            if m == 3 && d > 20 {
                e = String::from("OTOÑO");
            }
        }
        4 | 5 | 6 => {
            e = String::from("OTOÑO");
            if m == 6 && d > 21 {
                e = String::from("INVIERNO");
            }
        }
        7 | 8 | 9 => {
            e = String::from("INVIERNO");
            if m == 9 && d > 22 {
                e = String::from("PRIMAVERA");
            }
        }
        10 | 11 | 12 => {
            e = String::from("PRIMAVERA");
            if m == 12 && d > 20 {
                e = String::from("VERANO");
            }
        }
        _ => {}
    }
    println!();
    println!("Estacion: {}", e);
}
