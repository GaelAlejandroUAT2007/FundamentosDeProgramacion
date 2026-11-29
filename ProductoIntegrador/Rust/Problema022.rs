use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let DESC_G: f64 = 0.15;
    let DESC_A: f64 = 0.2;
    let REC_G: f64 = 0.1;
    let REC_A: f64 = 0.05;
    let mut mc: f64 = 0.0;
    let mut m: f64 = 0.0;
    let mut tp: f64 = 0.0;
    let mut tc: char = ' ';
    let mut fp: char = ' ';
    let mut r: String = String::new();
    print!("Monto de compra: ");
    mc = leer().parse::<f64>().unwrap();
    print!("Tipo de cliente: ");
    tc = leer().chars().next().unwrap();
    print!("Forma de pago: ");
    fp = leer().chars().next().unwrap();
    if tc == 'G' {
        if fp == 'C' {
            m = mc * DESC_G;
            tp = mc - m;
            r = String::from("DESCUENTO 15%");
        }
        else {
            m = mc * REC_G;
            tp = mc + m;
            r = String::from("RECARGO 10%");
        }
    }
    else {
        if fp == 'C' {
            m = mc * DESC_A;
            tp = mc - m;
            r = String::from("DESCUENTO 20%");
        }
        else {
            m = mc * REC_A;
            tp = mc + m;
            r = String::from("RECARGO 5%");
        }
    }
    println!();
    println!("{}: {}", r, m);
    println!("Total a pagar: {}", tp);
}
