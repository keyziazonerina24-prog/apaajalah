import java.util.Scanner;

public class PosisiPemain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nomor punggung: ");
        int no = sc.nextInt();

        if (no % 2 == 0) {
            System.out.println("Target Attacker");
            if (no >= 50 && no <= 100) {
                System.out.println("Berhak dipilih menjadi Capten Team");
            }
        } else {
            System.out.println("Defender");
            if (no > 90) {
                System.out.println("Playmaker");
            }
            if (no % 15 == 0) {
                System.out.println("Keeper");
            }
        }
    }
}

