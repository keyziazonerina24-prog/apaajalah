import java.util.Scanner;

public class OperasiAritmatika {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input bilangan pertama
        System.out.print("masukan bilangan 1 : ");
        double bil1 = input.nextDouble();

        // Input bilangan kedua
        System.out.print("masukan bilangan 2 : ");
        double bil2 = input.nextDouble();

        // input operator
        System.out.print("masukan Operator (+, -, *, /, %) : ");
        char op = input.next().charAt(0);

        String hasil = (op == '+') ? ("Hasil penjumlahan " + bil1 + " dan " + bil2 + " adalah " + (bil1 + bil2)) :
                       (op == '-') ? ("Hasil pengurangan " + bil1 + " dan " + bil2 + " adalah " + (bil1 - bil2)) :
                       (op == '*') ? ("Hasil perkalian " + bil1 + " dan " + bil2 + " adalah " + (bil1 * bil2)) :
                       (op == '/') ? ("Hasil pembagian " + bil1 + " dan " + bil2 + " adalah " + (bil1 / bil2)) :
                       (op == '%') ? ("Hasil modulus " + bil1 + " dan " + bil2 + " adalah " + (bil1 % bil2)) :
                       "Operator tidak valid!";

        // Cetak hasil
        System.out.println(hasil);

        input.close();
    }
}

