use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut p: i32 = 0;
    let mut f: String = String::from("");
    print!("Puntaje: ");
    p = leer().parse::<i32>().unwrap();
    if p >= 70 && p <= 79 {
        f = String::from("CIENCIAS");
    }
    else if p >= 80 && p <= 89 {
        f = String::from("INDUSTRIAL");
    }
    else if p >= 90 && p <= 99 {
        f = String::from("ELECTRONICA");
    }
    else if p >= 100 {
        f = String::from("SISTEMAS");
    }
    else {
        f = String::from("NINGUNA");
    }
    println!();
    println!("Facultad: {}", f);
}
