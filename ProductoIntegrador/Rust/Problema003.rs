use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut vv: f64 = 0.0;
    let mut igv: f64 = 0.0;
    let mut pv: f64 = 0.0;
    print!("Valor de venta: ");
    vv = leer().parse::<f64>().unwrap();
    igv = vv * 0.19;
    pv = vv + igv;
    println!();
    println!("IGV: {}", igv);
    println!("precio de venta: {}", pv);
}
