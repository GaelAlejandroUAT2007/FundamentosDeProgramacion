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
    d = d + 1;
    if d > dmax {
        d = 1;
        m +=1;
        if m == 13 {
            m = 1;
            a += 1;
        }
    }
    println!();
    println!("Dia: {}", d);
    println!("Mes: {}", m);
    println!("Año: {}", a);
}
