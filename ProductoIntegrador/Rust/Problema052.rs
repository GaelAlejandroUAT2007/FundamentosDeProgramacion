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
    let mut d: i32 = 0;
    let mut t: i32 = 0;
    let mut r: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    t = n;
    while t > 0 {
        d = t % 10;
        t = t / 10;
        i = i * 10 + d;
    }
    if n == i {
        r = String::from("ES CAPICUA");
    }
    else {
        r = String::from("NO ES CAPICUA");
    }
    println!();
    println!("Resultado: {}", r);
}
