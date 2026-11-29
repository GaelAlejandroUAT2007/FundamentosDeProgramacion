use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n1: i32 = 0;
    let mut n2: i32 = 0;
    let mut n3: i32 = 0;
    let mut mayor: i32 = 0;
    let mut inter: i32 = 0;
    let mut menor: i32 = 0;
    print!("Numero 1: ");
    n1 = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n2 = leer().parse::<i32>().unwrap();
    print!("Numero 3: ");
    n3 = leer().parse::<i32>().unwrap();
    if n1 > n2 && n1 > n3 {
        mayor = n1;
    }
    else {
        if n2 > n1 && n2 > n3 {
            mayor = n2;
        }
        else {
            mayor = n3;
        }
    }
    if n1 < n2 && n1 < n3 {
        menor = n1;
    }
    else {
        if n2 < n1 && n2 < n3 {
            menor = n2;
        }
        else {
            menor = n3;
        }
    }
    inter = (n1 + n2 + n3) - (mayor + menor);
    println!();
    println!("Mayor: {}", mayor);
    println!("Intermedio: {}", inter);
    println!("Menor : {}", menor);
}
