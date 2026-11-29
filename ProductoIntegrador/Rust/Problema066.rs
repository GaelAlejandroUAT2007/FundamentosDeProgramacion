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
    let mut nm: i32 = 0;
    let mut c: i32 = 0;
    let mut i: i32 = 0;
    print!("Num. Inicial: ");
    ni = leer().parse::<i32>().unwrap();
    print!("Num. Final: ");
    nf = leer().parse::<i32>().unwrap();
    print!("Num. Multiplo: ");
    nm = leer().parse::<i32>().unwrap();
    i = ni;
    while i<=nf {
        if i % nm == 0 {
            c += 1;
        }
        i += 1;
    }
    println!();
    println!("Cantidad: {}", c);
}
