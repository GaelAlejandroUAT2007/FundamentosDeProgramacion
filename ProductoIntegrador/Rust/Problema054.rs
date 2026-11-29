use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut b: i32 = 0;
    let mut d: i32 = 0;
    let mut flag: bool = false;
    let mut r: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    print!("Base: ");
    b = leer().parse::<i32>().unwrap();
    flag = true;
    while n > 0 {
        d = n % 10;
        n /= 10;
        if d >= b {
            flag = false;
            break;
        }
    }
    if flag {
        r = String::from("BASE CORRECTA");
    }
    else {
        r = String::from("BASE INCORRECTA");
    }
    println!();
    println!("Resultado: {}", r);
}
