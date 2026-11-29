use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut s0: i32 = 0;
    let mut s1: i32 = 0;
    let mut s2: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut n: [[i32; 3]; 4] = [[0; 3]; 4];
    print!("Numero (0,0): ");
    n[(0) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (0,1): ");
    n[(0) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (0,2): ");
    n[(0) as usize][(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,0): ");
    n[(1) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,1): ");
    n[(1) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,2): ");
    n[(1) as usize][(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (2,0): ");
    n[(2) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (2,1): ");
    n[(2) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (2,2): ");
    n[(2) as usize][(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (3,0): ");
    n[(3) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (3,1): ");
    n[(3) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (3,2): ");
    n[(3) as usize][(2) as usize] = leer().parse::<i32>().unwrap();
    i = 0;
    while i<=3 {
        s0 += n[(i) as usize][(0) as usize];
        s1 += n[(i) as usize][(1) as usize];
        s2 += n[(i) as usize][(2) as usize];
        i += 1;
    }
    println!();
    println!("Suma Col. 0: {}", s0);
    println!("Suma Col. 1: {}", s1);
    println!("Suma Col. 2: {}", s2);
}
