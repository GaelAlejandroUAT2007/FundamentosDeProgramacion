use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let D1: f64 = 0.1;
    let D2: f64 = 0.2;
    let D3: f64 = 0.3;
    let IGV: f64 = 0.19;
    let mut c: f64 = 0.0;
    let mut m_d: f64 = 0.0;
    let mut m_igv: f64 = 0.0;
    let mut p: f64 = 0.0;
    print!("Consumo: ");
    c = leer().parse::<f64>().unwrap();
    if c > 200.0 {
        m_d = c * D3;
    }
    else {
        if c > 100.0 {
            m_d = c * D2;
        }
        else {
            m_d = c * D1;
        }
    }
    m_igv = (c - m_d) * IGV;
    p = c - m_d + m_igv;
    println!();
    println!("Monto descuento: {}", m_d);
    println!("Impuesto IGV: {}", m_igv);
    println!("Importe a pagar: {}", p);
}
