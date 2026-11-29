use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn Ordenar(n: &mut [i32; 4]) {
    let mut tmp: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut LI: i32 = 0;
    let mut LS: i32 = 0;
    LI = 0;
    LS = 3;
    i = LI;
    while i <= LS - 1 {
        j = LI;
        while j <= LS - 1 {
            if n[(j) as usize] > n[(j + 1) as usize] {
                tmp = n[(j) as usize];
                n[(j) as usize] = n[(j + 1) as usize];
                n[(j + 1) as usize] = tmp;
            }
            j += 1;
        }
        i += 1;
    }
}

fn main() {
    let mut n: [i32; 4] = [0; 4];
    print!("Numero 1: ");
    n[(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n[(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 3: ");
    n[(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 4: ");
    n[(3) as usize] = leer().parse::<i32>().unwrap();
    Ordenar(&mut n);
    println!();
    print!("Ordenado \n");
    println!("Numero 1: {}", n[(0) as usize]);
    println!("Numero 2: {}", n[(1) as usize]);
    println!("Numero 3: {}", n[(2) as usize]);
    println!("Numero 4: {}", n[(3) as usize]);
}
