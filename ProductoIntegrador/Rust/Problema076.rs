use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut c: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut a: [i32; 4] = [0; 4];
    let mut b: [i32; 4] = [0; 4];
    print!("Arreglo A  \n");
    print!("========== \n");
    print!("Numero 1: ");
    a[(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    a[(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 3: ");
    a[(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 4: ");
    a[(3) as usize] = leer().parse::<i32>().unwrap();
    println!();
    print!("Arreglo B  \n");
    print!("========== \n");
    print!("Numero 1: ");
    b[(0) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    b[(1) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 3: ");
    b[(2) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 4: ");
    b[(3) as usize] = leer().parse::<i32>().unwrap();
    i = 0;
    while i <=3 {
        j = 0;
        while j <=3 {
            if a[(i) as usize] == b[(j) as usize] {
                c += 1;
            }
            j += 1;
        }
        i += 1;
    }
    println!();
    println!("Cantidad: {}", c);
}
