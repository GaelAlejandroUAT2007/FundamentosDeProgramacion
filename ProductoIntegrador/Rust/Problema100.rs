use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn Factorial(num: i32) -> i32 {
    let mut i: i32 = 0;
    let mut f: i32 = 0;
    f = 1;
    i = 1;
    while i<=num {
        f *= i;
        i += 1;
    }
    return f;
}

fn main() {
    let mut n: i32 = 0;
    let mut f: i32 = 0;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    f = Factorial(n);
    println!();
    println!("Factorial: {}", f);
}
