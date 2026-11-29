use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut nb: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut p1: i32 = 0;
    let mut p2: i32 = 0;
    let mut r: String = String::from("");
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
    print!("Numero a buscar: ");
    nb = leer().parse::<i32>().unwrap();
    r = String::from("NO EXISTE");
    p1 = -1;
    p2 = -1;
    i = 0;
    while i<=3 {
        j = 0;
        while j<=2 {
            if n[(i) as usize][(j) as usize] == nb {
                r = String::from("SI EXISTE");
                p1 = i;
                p2 = j;
                break;
            }
            j += 1;
        }
        if r == "SI EXISTE" {
            break;
        }
        i += 1;
    }
    println!();
    println!("Respuesta: {}", r);
    println!("Posicion 1era Dim.: {}", p1);
    println!("Posicion 2da Dim.: {}", p2);
}
