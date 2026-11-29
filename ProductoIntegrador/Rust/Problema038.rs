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
    let mut a: i32 = 0;
    let mut dmax: i32 = 0;
    let mut r: String = String::from("");
    print!("Dia: ");
    d = leer().parse::<i32>().unwrap();
    print!("Mes: ");
    m = leer().parse::<i32>().unwrap();
    print!("Año: ");
    a = leer().parse::<i32>().unwrap();
    match m {
        1 | 3 | 5 | 7 | 8 | 10 | 12 => {
            dmax = 31;
        }
        4 | 6 | 9 | 11 => {
            dmax = 30;
        }
        2 => {
            if a % 4 == 0 && (!(a % 100 == 0) || a % 400 == 0) {
                dmax = 29;
            }
            else {
                dmax = 28;
            }
        }
        _ => {}
    }
    if (d > 0 && d <= dmax) && (m > 0 && m < 13) && a > 0 {
        r = String::from("CORRECTO");
    }
    else {
        r = String::from("INCORRECTO");
    }
    println!();
    println!("Respuesta: {}", r);
}
