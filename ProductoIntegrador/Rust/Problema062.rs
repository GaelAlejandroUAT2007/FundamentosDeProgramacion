use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut s: i32 = 0;
    let mut i: i32 = 0;
    let mut r: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    i = 1;
    while i <= n / 2 {
        if n % i == 0 {
            s += i;
        }
        i += 1;
    }
    if n == s {
        r = String::from("PERFECTO");
    }
    else {
        r = String::from("NO ES PERFECTO");
    }
    println!();
    println!("Resultado: {}", r);
}
