use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut m: i32 = 0;
    let mut a: i32 = 0;
    let mut d: i32 = 0;
    let mut ml: String = String::from("");
    print!("Mes: ");
    m = leer().parse::<i32>().unwrap();
    print!("Año: ");
    a = leer().parse::<i32>().unwrap();
    match m {
        1 => {
            d = 31;
            ml = String::from("ENERO");
        }
        2 => {
            if a % 4 == 0 && (a % 100 != 0 || a % 400 == 0) {
                d = 29;
            }
            else {
                d = 28;
            }
            ml = String::from("FEBRERO");
        }
        3 => {
            d = 31;
            ml = String::from("MARZO");
        }
        4 => {
            d = 30;
            ml = String::from("ABRIL");
        }
        5 => {
            d = 31;
            ml = String::from("MAYO");
        }
        6 => {
            d = 30;
            ml = String::from("JUNIO");
        }
        7 => {
            d = 31;
            ml = String::from("JULIO");
        }
        8 => {
            d = 31;
            ml = String::from("AGOSTO");
        }
        9 => {
            d = 30;
            ml = String::from("SEPTIEMBRE");
        }
        10 => {
            d = 31;
            ml = String::from("OCTUBRE");
        }
        11 => {
            d = 30;
            ml = String::from("NOVIEMBRE");
        }
        12 => {
            d = 31;
            ml = String::from("DICIEMBRE");
        }
        _ => {}
    }
    println!();
    println!("Mes: {}", ml);
    println!("Dias: {}", d);
}
