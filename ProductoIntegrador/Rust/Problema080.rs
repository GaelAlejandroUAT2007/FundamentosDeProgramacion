use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut cp: i32 = 0;
    let mut ci: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut n: [[i32; 2]; 3] = [[0; 2]; 3];
    print!("Numero (0,0): ");
    n[(0) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (0,1): ");
    n[(0) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,0): ");
    n[(1) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,1): ");
    n[(1) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (2,0): ");
    n[(2) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (2,1): ");
    n[(2) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    i = 0;
    while i<=2 {
        j = 0;
        while j<=1 {
            if n[(i) as usize][(j) as usize] % 2 == 0 {
                cp += 1;
            }
            else {
                ci += 1;
            }
            j += 1;
        }
        i += 1;
    }
    println!();
    println!("Cant. Pares: {}", cp);
    println!("Cant. Impares: {}", ci);
}
