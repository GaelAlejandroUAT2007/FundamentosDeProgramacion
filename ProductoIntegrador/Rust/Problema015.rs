use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut r: String = String::new();
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    if n % 2 == 0 {
        r = String::from("PAR");
    }
    else {
        r = String::from("IMPAR");
    }
    println!();
    println!("Resultado: {}", r);
}
