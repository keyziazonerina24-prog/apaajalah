import java.util.Scanner;

public class MafiaChecker {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = sc.nextLine();
        System.out.print("Umur: ");
        int umur = sc.nextInt();
        sc.nextLine();
        System.out.print("Tempat Tinggal: ");
        String tempat = sc.nextLine();
        System.out.print("Tabungan ($): ");
        double tabungan = sc.nextDouble();

        tempat = tempat.toLowerCase();

        if (umur > 40 && (tempat.equals("nevada") || tempat.equals("new york") || tempat.equals("havana")) && tabungan > 10000000) {
            System.out.println(nama + " kemungkinan anggota mafia dengan Don.");
        } else if (umur >= 25 && umur <= 40 && (tempat.equals("new jersey") || tempat.equals("manhattan") || tempat.equals("nevada")) && tabungan >= 1000000 && tabungan <= 2000000) {
            System.out.println(nama + " kemungkinan anggota mafia dengan Underboss.");
        } else if (umur >= 18 && umur <= 24 && (tempat.equals("california") || tempat.equals("detroit") || tempat.equals("boston")) && tabungan < 1000000) {
            System.out.println(nama + " kemungkinan anggota mafia dengan Capo.");
        } else {
            System.out.println(nama + " tidak mencurigakan.");
        }
    }
}
