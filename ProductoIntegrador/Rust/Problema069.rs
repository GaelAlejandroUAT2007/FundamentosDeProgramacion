use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut c: i32 = 0;
    let mut i: i32 = 0;
    let mut j: i32 = 0;
    let mut flag: bool = false;
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    i = 2;
    while i<=n {
        flag = true;
        j = 2;
        while j <= i / 2 {
            if i % j == 0 {
                flag = false;
                break;
            }
            j  += 1;
        }
        if flag {
            c += 1;
            flag = true;
        }
        i += 1;
    }
    println!();
    println!("Cantidad: {}", c);
}
