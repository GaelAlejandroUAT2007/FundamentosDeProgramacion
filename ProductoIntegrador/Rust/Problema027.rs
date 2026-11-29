use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut l: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    match n {
        0 => {
            l = String::from("CERO");
        }
        1 => {
            l = String::from("UNO");
        }
        2 => {
            l = String::from("DOS");
        }
        3 => {
            l = String::from("TRES");
        }
        4 => {
            l = String::from("CUATRO");
        }
        5 => {
            l = String::from("CINCO");
        }
        6 => {
            l = String::from("SEIS");
        }
        7 => {
            l = String::from("SIETE");
        }
        8 => {
            l = String::from("OCHO");
        }
        9 => {
            l = String::from("NUEVE");
        }
        _ => {}
    }
    println!();
    println!("Letra: {}", l);
}
