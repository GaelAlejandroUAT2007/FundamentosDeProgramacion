use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut i: i32 = 0;
    let mut flag: bool = false;
    let mut r: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    flag = true;
    i = 2;
    i = 2;
    while i<=n/2 {
        if n % i == 0 {
            flag = false;
            break;
        }
        i += 1;
    }
    if flag {
        r = String::from("ES PRIMO");
    }
    else {
        r = String::from("NO ES PRIMO");
    }
    println!();
    println!("Respuesta: {}", r);
}
