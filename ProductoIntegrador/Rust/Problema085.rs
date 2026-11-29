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
    let mut x: i32 = 0;
    let mut LS: i32 = 0;
    let mut n: [[i32; 3]; 3] = [[0; 3]; 3];
    let mut o: [i32; 9] = [0; 9];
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
    x = 0;
    i = 0;
    while i<=2 {
        j = 0;
        while j<=2 {
            o[(x) as usize] = n[(i) as usize][(j) as usize];
            x += 1;
            j += 1;
        }
        i += 1;
    }
    LS = (o.len() as i32) - 1;
    i = 0;
    while i<=LS - 1 {
        j = 0;
        while j <= LS - 1 {
            if o[(j) as usize] > o[(j + 1) as usize] {
                tmp = o[(j + 1) as usize];
                o[(j + 1) as usize] = o[(j) as usize];
                o[(j) as usize] = tmp;
            }
            j += 1;
        }
        i += 1;
    }
    x = 0;
    i = 0;
    while i<=2 {
        j = 0;
        while j<=2 {
            n[(i) as usize][(j) as usize] = o[(x) as usize];
            x += 1;
            j += 1;
        }
        i += 1;
    }
    println!();
    print!("Ordenado\n");
    println!("Numero (0,0): {}", n[(0) as usize][(0) as usize]);
    println!("Numero (0,1): {}", n[(0) as usize][(1) as usize]);
    println!("Numero (0,2): {}", n[(0) as usize][(2) as usize]);
    println!("Numero (1,0): {}", n[(1) as usize][(0) as usize]);
    println!("Numero (1,1): {}", n[(1) as usize][(1) as usize]);
    println!("Numero (1,2): {}", n[(1) as usize][(2) as usize]);
    println!("Numero (2,0): {}", n[(2) as usize][(0) as usize]);
    println!("Numero (2,1): {}", n[(2) as usize][(1) as usize]);
    println!("Numero (2,2): {}", n[(2) as usize][(2) as usize]);
}
