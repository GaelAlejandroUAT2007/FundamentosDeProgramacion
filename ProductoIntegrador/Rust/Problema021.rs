use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut t: i32 = 0;
    let mut c: String = String::new();
    print!("Temperatura: ");
    t = leer().parse::<i32>().unwrap();
    if t < 10 {
        c = String::from("FRIO");
    }
    else {
        if t >= 10 && t <= 20 {
            c = String::from("NUBLADO");
        }
        else {
            if t >= 21 && t <= 30 {
                c = String::from("CALOR");
            }
            else {
                c = String::from("TROPICAL");
            }
        }
    }
    println!();
    println!("Clima: {}", c);
}
