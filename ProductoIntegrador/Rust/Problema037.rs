use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut d1: i32 = 0;
    let mut d2: i32 = 0;
    let mut d3: i32 = 0;
    let mut p: String = String::from("");
    print!("Dado 1: ");
    d1 = leer().parse::<i32>().unwrap();
    print!("Dado 2: ");
    d2 = leer().parse::<i32>().unwrap();
    print!("Dado 3: ");
    d3 = leer().parse::<i32>().unwrap();
    if d1 == 6 && d2 == 6 && d3 == 6 {
        p = String::from("ORO");
    }
    else if d1 == 6 && d2 == 6 || d1 == 6 && d3 == 6 || d2 == 6 && d3 == 6 {
        p = String::from("PLATA");
    }
    else if d1 == 6 || d2 == 6 || d3 == 6 {
        p = String::from("BRONCE");
    }
    else {
        p = String::from("PERDIO");
    }
    println!();
    println!("Premio: {}", p);
}
