use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut d: i32 = 0;
    let mut i: i32 = 0;
    let mut c: i32 = 0;
    let mut n: [i32; 5] = [0; 5];
    print!("Numero 1: ");
    n[(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n[(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 3: ");
    n[(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 4: ");
    n[(3) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 5: ");
    n[(4) as usize] = leer().parse::<i32>().unwrap();
    print!("Divisor: ");
    d = leer().parse::<i32>().unwrap();
    i = 0;
    while i <= 4 {
        if n[(i) as usize] % d == 0 {
            c += 1;
        }
        i += 1;
    }
    println!();
    println!("Cantidad: {}", c);
}
