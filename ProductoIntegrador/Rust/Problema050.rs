use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut t: i32 = 0;
    let mut d: i32 = 0;
    let mut s: i32 = 0;
    let mut n: i32 = 0;
    let mut r: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    t = n;
    while t > 0 {
        d = t % 10;
        t /= 10;
        s + ((d as f64).powf(3.0) as i32);
    }
    if n == s {
        r = String::from("CUBO PERFECTO");
    }
    else {
        r = String::from("NO ES CUBO PERFECTO");
    }
    println!();
    println!("Resultado: {}", r);
}
