package Tugas;
import java.util.Scanner;
public class Main {
    static Line inputLine(Scanner input, String nama) {
        Line line = new Line();

        IO.println("Masukkan koordinat " + nama);
        IO.print("x1 (x titik awal)  : ");
        line.X1 = input.nextDouble();
        IO.print("x2 (y titik awal)  : ");
        line.X2 = input.nextDouble();
        IO.print("x3 (x titik akhir) : ");
        line.Y1 = input.nextDouble();
        IO.print("x4 (y titik akhir) : ");
        line.Y2 = input.nextDouble();

        return line;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         Line a = inputLine(scanner, "Garis A");
        Line b = inputLine(scanner, "Garis B");

        IO.println("");
        IO.println("Panjang Garis A : " + a.getLength());
        IO.println("Panjang Garis B : " + b.getLength());

        IO.println("A lebih panjang dari B?  " + a.isGreater(a, b));
        IO.println("A lebih pendek dari B?   " + a.isLess(a, b));
        IO.println("A sama panjang dengan B? " + a.isEqual(a, b));

        scanner.close();
    }
}

