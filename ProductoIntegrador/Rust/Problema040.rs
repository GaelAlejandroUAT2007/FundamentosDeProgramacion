use std::io::{self, Write};

fn leer() -> String {
    io::stdout().flush().unwrap();
    let mut s = String::new();
    io::stdin().read_line(&mut s).unwrap();
    s.trim().to_string()
}

fn main() {
    let mut n: i32 = 0;
    let mut u: i32 = 0;
    let mut d: i32 = 0;
    let mut c: i32 = 0;
    let mut m: i32 = 0;
    let mut r: String = String::from("");
    print!("Numero: ");
    n = leer().parse::<i32>().unwrap();
    if n <= 3999 {
        u = n % 10;
        n = n / 10;
        d = n % 10;
        n = n / 10;
        c = n % 10;
        n = n / 10;
        m = n % 10;
        match m {
            1 => {
                r = String::from("M");
            }
            2 => {
                r = String::from("MM");
            }
            3 => {
                r = String::from("MMM");
            }
            _ => {}
        }
        match c {
            1 => {
                r = r + "C";
            }
            2 => {
                r = r + "CC";
            }
            3 => {
                r = r + "CCC";
            }
            4 => {
                r = r + "CD";
            }
            5 => {
                r = r + "D";
            }
            6 => {
                r = r + "DC";
            }
            7 => {
                r = r + "DCC";
            }
            8 => {
                r = r + "DCCC";
            }
            9 => {
                r = r + "CM";
            }
            _ => {}
        }
        match d {
            1 => {
                r = r + "X";
            }
            2 => {
                r = r + "XX";
            }
            3 => {
                r = r + "XXX";
            }
            4 => {
                r = r + "XL";
            }
            5 => {
                r = r + "L";
            }
            6 => {
                r = r + "LX";
            }
            7 => {
                r = r + "LXX";
            }
            8 => {
                r = r + "LXXX";
            }
            9 => {
                r = r + "XC";
            }
            _ => {}
        }
        match u {
            1 => {
                r = r + "I";
            }
            2 => {
                r = r + "II";
            }
            3 => {
                r = r + "III";
            }
            4 => {
                r = r + "IV";
            }
            5 => {
                r = r + "V";
            }
            6 => {
                r = r + "VI";
            }
            7 => {
                r = r + "VII";
            }
            8 => {
                r = r + "VIII";
            }
            9 => {
                r = r + "IX";
            }
            _ => {}
        }
    }
    println!();
    println!("Romano: {}", r);
}
