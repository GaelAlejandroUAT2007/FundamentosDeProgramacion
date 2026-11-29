use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn ParImpar(num: i32, res: &mut String) {
    let mut r: String = String::from("");
    if num % 2 == 0 {
        r = String::from("PAR");
    }
    else {
        r = String::from("IMPAR");
    }
    *res = r;
}

fn main() {
    let mut n: i32 = 0;
    let mut r: String = String::new();
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    ParImpar(n, &mut r);
    println!();
    println!("Resultado: {}", r);
}
