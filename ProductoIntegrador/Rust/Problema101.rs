use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn Sumar(num: &[i32; 5]) -> i32 {
    let mut s: i32 = 0;
    let mut i: i32 = 0;
    i = 0;
    while i <= 4 {
        s += num[(i) as usize];
        i += 1;
    }
    return s;
}

fn main() {
    let mut s: i32 = 0;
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
    s = Sumar(&n);
    println!();
    println!("Suma: {}", s);
}
