use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut nb: i32 = 0;
    let mut p: i32 = 0;
    let mut i: i32 = 0;
    let mut r: String = String::from("");
    let mut n: [i32; 7] = [0; 7];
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
    print!("Numero 6: ");
    n[(5) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero 7: ");
    n[(6) as usize] = leer().parse::<i32>().unwrap();
    print!("Numero a buscar: ");
    nb = leer().parse::<i32>().unwrap();
    r = String::from("NO EXISTE");
    p = -1;
    i = 0;
    while i <=6 {
        if n[(i) as usize] == nb {
            r = String::from("EXISTE");
            p = i;
            break;
        }
        i += 1;
    }
    println!();
    println!("Respuesta: {}", r);
    println!("Posicion: {}", p);
}
