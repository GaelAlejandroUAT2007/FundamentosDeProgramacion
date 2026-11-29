use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: i32 = 0;
    let mut p: i32 = 0;
    let mut precio: i32 = 0;
    print!("Calidad: ");
    c = leer().parse::<i32>().unwrap();
    print!("Producto: ");
    p = leer().parse::<i32>().unwrap();
    match c {
        1 => {
            match p {
                1 => {
                    precio = 5000;
                }
                2 => {
                    precio = 4500;
                }
                3 => {
                    precio = 4000;
                }
                _ => {}
            }
        }
        2 => {
            match p {
                1 => {
                    precio = 4500;
                }
                2 => {
                    precio = 4000;
                }
                3 => {
                    precio = 3500;
                }
                _ => {}
            }
        }
        3 => {
            match p {
                1 => {
                    precio = 4000;
                }
                2 => {
                    precio = 3500;
                }
                3 => {
                    precio = 3000;
                }
                _ => {}
            }
        }
        _ => {}
    }
    println!();
    println!("Precio: {}", precio);
}
