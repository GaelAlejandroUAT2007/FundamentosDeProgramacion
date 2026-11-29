use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut tmp: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut LS: i32 = 0;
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
    LS = 2;
    i = 0;
    while i<=LS - 1 {
        j = 0;
        while j<=LS - 1 {
            if n[(j) as usize][(0) as usize] > n[(j + 1) as usize][(0) as usize] {
                tmp = n[(j) as usize][(0) as usize];
                n[(j) as usize][(0) as usize] = n[(j + 1) as usize][(0) as usize];
                n[(j + 1) as usize][(0) as usize] = tmp;
            }
            if n[(j) as usize][(1) as usize] > n[(j + 1) as usize][(1) as usize] {
                tmp = n[(j) as usize][(1) as usize];
                n[(j) as usize][(1) as usize] = n[(j + 1) as usize][(1) as usize];
                n[(j + 1) as usize][(1) as usize] = tmp;
            }
            j += 1;
        }
        i += 1;
    }
    println!();
    print!("Ordenado por columnas\n");
    println!("Numero (0,0): {}", n[(0) as usize][(0) as usize]);
    println!("Numero (0,1): {}", n[(0) as usize][(1) as usize]);
    println!("Numero (1,0): {}", n[(1) as usize][(0) as usize]);
    println!("Numero (1,1): {}", n[(1) as usize][(1) as usize]);
    println!("Numero (2,0): {}", n[(2) as usize][(0) as usize]);
    println!("Numero (2,1): {}", n[(2) as usize][(1) as usize]);
}
