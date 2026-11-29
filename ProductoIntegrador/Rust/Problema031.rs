use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut p: i32 = 0;
    let mut c: String = String::from("");
    print!("Promedio: ");
    p = leer().parse::<i32>().unwrap();
    if p >= 0 && p <= 5 {
        c = String::from("PESIMO");
    }
    else if p >= 6 && p <= 10 {
        c = String::from("MALO");
    }
    else if p >= 11 && p <= 14 {
        c = String::from("REGULAR");
    }
    else if p >= 15 && p <= 17 {
        c = String::from("BUENO");
    }
    else if p >= 18 && p <= 20 {
        c = String::from("EXCELENTE");
    }
    println!();
    println!("Categoria: {}", c);
}
