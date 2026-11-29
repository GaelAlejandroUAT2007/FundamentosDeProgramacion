use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut i: i32 = 0;
    let mut n1: i32 = 0;
    let mut n2: i32 = 0;
    let mut s1: i32 = 0;
    let mut s2: i32 = 0;
    let mut r: String = String::from("");
    print!("Numero 1: ");
    n1 = leer().parse::<i32>().unwrap();
    print!("Numero 2: ");
    n2 = leer().parse::<i32>().unwrap();
    i = 1;
    while i <= n1 / 2 {
        if n1 % i == 0 {
            s1 += i;
        }
        i += 1;
    }
    i = 1;
    while i <= n2 / 2 {
        if n2 % i == 0 {
            s2 += i;
        }
        i += 1;
    }
    if n1 == s2 && n2 == s1 {
        r = String::from("SON AMIGOS");
    }
    else {
        r = String::from("NO SON AMIGOS");
    }
    println!();
    println!("Resultado: {}", r);
}
