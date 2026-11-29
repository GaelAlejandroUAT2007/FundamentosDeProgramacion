use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut ni: i32 = 0;
    let mut nf: i32 = 0;
    let mut cp: i32 = 0;
    let mut cn: i32 = 0;
    let mut i: i32 = 0;
    print!("Num. Inicial: ");
    ni = leer().parse::<i32>().unwrap();
    print!("Num. Final: ");
    nf = leer().parse::<i32>().unwrap();
    i = ni;
    while i <= nf {
        if i != 0 {
            if i < 0 {
                cn += 1;
            }
            else {
                cp += 1;
            }
        }
        i += 1;
    }
    println!();
    println!("Cant. Positivo: {}", cp);
    println!("Cant. Negativo: {}", cn);
}
