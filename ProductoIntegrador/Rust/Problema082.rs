use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut a: [[i32; 2]; 2] = [[0; 2]; 2];
    let mut b: [[i32; 2]; 2] = [[0; 2]; 2];
    let mut c: [[i32; 2]; 2] = [[0; 2]; 2];
    print!("Arreglos A: \n");
    print!("=========== \n");
    print!("Numero (0,0): ");
    a[(0) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (0,1): ");
    a[(0) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,0): ");
    a[(1) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,1): ");
    a[(1) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    println!();
    print!("Arreglos B: \n");
    print!("=========== \n");
    print!("Numero (0,0): ");
    b[(0) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (0,1): ");
    b[(0) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,0): ");
    b[(1) as usize][(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero (1,1): ");
    b[(1) as usize][(1) as usize] = leer().parse::<i32>().unwrap();
    i = 0;
    while i<=1 {
        j = 0;
        while j<=1 {
            c[(i) as usize][(j) as usize] = a[(i) as usize][(j) as usize] + b[(i) as usize][(j) as usize];
            j += 1;
        }
        i += 1;
    }
    print!("Arreglos C: \n");
    print!("=========== \n");
    println!("Numero (0,0): {}", c[(0) as usize][(0) as usize]);
    println!("Numero (0,1): {}", c[(0) as usize][(1) as usize]);
    println!("Numero (1,0): {}", c[(1) as usize][(0) as usize]);
    println!("Numero (1,1): {}", c[(1) as usize][(1) as usize]);
}
